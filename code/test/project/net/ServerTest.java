package project.net;


import com.google.cloud.Tuple;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {
    public static Thread serverThread;
    public static User user1;
    public static User user2;
    public static Socket user2Socket;
    public static ObjectInputStream user2ois;
    public static ObjectOutputStream user2oos;

    @BeforeAll
    public static void setup() throws IOException, InterruptedException {
        // Start the server
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.setDaemon(true);
        serverThread.start();

        // Wait for port file to be created
        File portFile = new File("target/port");
        int maxTries = 50;
        while (!portFile.exists() && maxTries-- > 0) {
            Thread.sleep(100); // wait up to 5 seconds total
        }
        assertTrue(portFile.exists(), "Server port file was not created in time.");

        // Now safely attempt client connection
        maxTries = 50;
        while (!Client.connectToServer("127.0.0.1", Server.getServerPort()) && maxTries-- > 0) {
            Thread.sleep(100); // wait between retries
        }
        user1 = Database.readUserFromDBWithEmail("abc123@abc.ca");
        if (user1 == null) {
            user1 = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
        }
        LogInUser.login("abc123@abc.ca", "123456!");
        user2 = Database.readUserFromDBWithEmail("abc456@abc.ca");
        if (user2 == null) {
            user2 = RegisterUser.registerAccount("Test456", "abc456@abc.ca", "123456!");
        }


        user2Socket = new Socket("127.0.0.1", Server.getServerPort());
        user2oos = new ObjectOutputStream(user2Socket.getOutputStream());
        user2oos.flush();
        user2ois = new ObjectInputStream(user2Socket.getInputStream());

        user2oos.writeObject(new Message(MessageType.LOGIN, user2));

        try {
            Message ack = (Message) user2ois.readObject();
            assertEquals(MessageType.ACKNOWLEDGEMENT, ack.type);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }


    @AfterAll
    static void tearDown() {
        try {
            Server.stopServer(); // cleanly stop server

            // Connect dummy socket to unblock `accept()`
            try (Socket dummy = new Socket("127.0.0.1", Server.getServerPort())) {
                // just triggers `accept()` to exit
            } catch (IOException ignored) {}

            serverThread.join(3000);
            System.out.println("Server shutdown complete.");
        } catch (Exception e) {}
    }

    @Test
    public void testJoinQueue(){
        ArrayList<Object> requestData = new ArrayList<>();
        requestData.add(user1); // register user
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game they want to join

        Message message = new Message(MessageType.JOIN_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user1.getUserID());

        assertTrue(result,"Joining queue should return true");

        ArrayList<Object> requestData2 = new ArrayList<>();
        requestData2.add(user1); // register user
        requestData2.add(MatchManager.GameType.TIC_TAC_TOE);

        Message message2 = new Message(MessageType.LEAVE_QUEUE, requestData2);
        Server.handleRequest(message2, user1.getUserID());
    }

    @Test
    public void testLeaveQueue() {

        ArrayList<Object> requestData = new ArrayList<>();
        requestData.add(user1);
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game that we want to leave
        Message message = new Message(MessageType.JOIN_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user1.getUserID());
        assertEquals(true, result);
        Message message1 = new Message(MessageType.LEAVE_QUEUE,requestData);
        boolean result1 = Server.handleRequest(message1,user1.getUserID());
        assertEquals(true, result1);

    }
    @Test
    public void testLeaveQueue_NotInQueue(){
        ArrayList<Object> requestData = new ArrayList<>();
        requestData.add(user1);
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game that we want to leave
        Message message = new Message(MessageType.LEAVE_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user1.getUserID());
        assertEquals(false, result);
    }

    @Test
    public void testSendMove() throws Exception {

        // simulate a match between sender and opponent
        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2);

        // create a move message
        String moveData = "move-X-at-0-0";
        Message moveMessage = new Message(MessageType.SEND_MOVE, moveData);

        // call Server.handleRequest with sender's user ID
        boolean result = Server.handleRequest(moveMessage, user1.getUserID());
        Message user2ACK = (Message) user2ois.readObject();
        assertEquals(MessageType.RECEIVE_MOVE, user2ACK.type);
        assertTrue(result, "SEND_MOVE should return true if the opponent is connected and received the move.");
    }


    @Test
    public void testSendChatMessage() throws Exception{
        // register sender and recipient
        Client.loginUser(user1);

        // manually simulate a match (needed if message needs to reach known opponent)
        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2);

        // build a valid chat message
        HashSet<String> recipientIDs = new HashSet<>();
        recipientIDs.add(user2.getUserID());
        Client.ChatMessage chat = new Client.ChatMessage(user1.getUserID(), user1.getUsername(), "hey dawg!", recipientIDs);

        // cast as a Message
        Message message = new Message(MessageType.SEND_CHAT_MESSAGE, chat);
        boolean result = Server.handleRequest(message, user1.getUserID());
        Message user2ACK = (Message) user2ois.readObject();
        assertEquals(MessageType.RECEIVE_CHAT_MESSAGE, user2ACK.type);
        assertTrue(result, "SEND_CHAT_MESSAGE should return true when sent to online recipient.");
    }

    @Test
    public void getClientHandlerByID_validUserId_returnsClientHandler() {
        // log in user
        Client.loginUser(user1);

        // get client handler from the server
        ClientHandler handler = Server.getClientHandlerByID(user1.getUserID());

        // it should not be null and contain the correct user
        assertNotNull(handler, "ClientHandler should be found for valid user ID.");
        assertEquals(user1.getUserID(), handler.getUser().getUserID(), "Handler should match the logged-in user.");
    }

    @Test
    public void testOnlineUsersListContainsLoggedInUser() throws IOException {
//        List<String> onlineUsers = Server.getOnlineUsers();
//        assertTrue(onlineUsers.contains("Test"));


    }



    @Test
    public void testGetOnlineUsers(){
        ArrayList<User> onlineUsers = Server.getOnlineUsers();
        ArrayList<User> expected = new ArrayList<>();
        expected.add(user1);
        expected.add(user2);
        assertEquals(expected, onlineUsers);
    }

    @Test
    public void revokeFriendRequestNoFriend(){
        Client.FriendRequest friendRequest = new Client.FriendRequest(user1.getUserID(), "123456789");
        Message message = new Message(MessageType.SEND_REVOKE_FRIEND_REQUEST, friendRequest);
        boolean response = Server.handleRequest(message, user1.getUserID());
        // no friend so doesnt get a response
        assertEquals(false, response);
    }

    @Test
    public void testRequestMatchUserError(){
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), "123123123", MatchManager.GameType.TIC_TAC_TOE);
        Message message = new Message(MessageType.MATCH_REQUEST, challengeRequest);
        boolean response = Server.handleRequest(message, user1.getUserID());
        //error so doesnt read a response
        assertEquals(false, response);
    }

    @Test
    public void testHandleRequest_ChallengePlayer_ValidTarget_SendsChallenge() throws IOException, ClassNotFoundException {
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), user2.getUserID(), MatchManager.GameType.TIC_TAC_TOE);
        Server.handleRequest(new Message(MessageType.CHALLENGE_PLAYER, challengeRequest), user1.getUserID());

        // Read response send to user2
        Message obj1 = (Message) user2ois.readObject();

        assertEquals(obj1.type, MessageType.CHALLENGE_PLAYER);
        assertEquals(obj1.data, challengeRequest);
    }
    @Test
    public void handleRequest_sendFriendRequest_validTarget_sendsMessage() throws IOException, ClassNotFoundException {
        Client.FriendRequest friendRequest = new Client.FriendRequest(user1.getUserID(), user2.getUserID());
        Message message = new Message(MessageType.SEND_FRIEND_REQUEST, friendRequest);
        boolean response = Server.handleRequest(message, user2.getUserID());
        Message user2ACK = (Message) user2ois.readObject();
        assertEquals(MessageType.RECEIVE_FRIEND_REQUEST, user2ACK.type);
        assertTrue(response, "Handle request should return true when sent to online recipient.");
    }
    @Test
    public void makeMatch_twoUsersTest() throws IOException, ClassNotFoundException {

        Client.joinQueue(user1, MatchManager.GameType.TIC_TAC_TOE);

        ArrayList<Object> requestData2 = new ArrayList<>();
        requestData2.add(user2); // register user
        requestData2.add(MatchManager.GameType.TIC_TAC_TOE); // add the game they want to join
        Message userMsg2 = new Message(MessageType.JOIN_QUEUE, requestData2);
        user2oos.writeObject(userMsg2);//put second user in the queue for same game

        Message obj3 = (Message) user2ois.readObject();
        assertEquals(MessageType.ACKNOWLEDGEMENT, obj3.type);

        Message obj4 = (Message) user2ois.readObject();
        assertEquals(MessageType.MATCH_CREATED, obj4.type);
    }
    @Test
    public void requestMatchSuccessful() throws IOException, ClassNotFoundException {
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), user2.getUserID(), MatchManager.GameType.TIC_TAC_TOE);
        boolean result = Client.requestMatch(challengeRequest);
        assertEquals(true, result);

        Message obj2 = (Message) user2ois.readObject();
        assertEquals(MessageType.MATCH_CREATED, obj2.type);
    }
    @Test
    public void requestMatchUnsuccessful() throws IOException, ClassNotFoundException {
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), user1.getUserID(), MatchManager.GameType.TIC_TAC_TOE);
        boolean result = Client.requestMatch(challengeRequest);
        assertEquals(false, result);

    }
    @Test
    public void getOnlineUsersTest_NumberOfUsers(){
        //based on the beforeall, there should be 2 users
        ArrayList<User> listOfUsers = Server.getOnlineUsers();
        assertEquals(2, listOfUsers.size());
    }
    @Test
    public void getOnlineUsersTest_Users(){
        //based on the beforeall, there should be 2 users
        ArrayList<User> listOfUsers = Server.getOnlineUsers();
        assertEquals(user1, listOfUsers.get(0));
        assertEquals(user2, listOfUsers.get(1));
    }
//    @Test
//    public void sendMove_opponentNotFound_returnsFalse() {
//        // only login one user1
//        user1.logOut();
//        user2.logOut();
//
//        Client.loginUser(user1);
//
//        // do NOT create a match or login opponent
//        String moveData = "move-X-at-0-0";
//        Message moveMessage = new Message(MessageType.SEND_MOVE, moveData);
//
//        boolean result = Server.handleRequest(moveMessage, user1.getUserID());
//
//        assertFalse(result, "SEND_MOVE should return false if the opponent is not connected.");
//    }
}
