package project.net;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.*;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {
    public static Thread serverThread;
    public static User user1;
    public static User user2;
    public static Socket user2Socket;
    public static ObjectInputStream user2ois;
    public static ObjectOutputStream user2oos;

    @BeforeAll
    public static void setup() throws IOException {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        user1 = Database.readUserFromDBWithEmail("abc123@abc.ca");
        if (user1 == null) {
            user1 = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
        }
        LogInUser.login("abc123@abc.ca", "123456!");
        user2 = Database.readUserFromDBWithEmail("abc456@abc.ca");
        if (user2 == null) {
            user2 = RegisterUser.registerAccount("Test456", "abc456@abc.ca", "123456!");
        }
        LogInUser.login("abc456@abc.ca", "123456!");

        user2Socket = new Socket("127.0.0.1", Server.getServerPort());
        user2oos = new ObjectOutputStream(user2Socket.getOutputStream());
        user2oos.flush();
        user2ois = new ObjectInputStream(user2Socket.getInputStream());

        Client.connectToServer("127.0.0.1", Server.getServerPort());
    }

    @AfterAll
    public static void cleanup(){
        serverThread.interrupt();
    }

    @Test
    public void testServerLogin() {
        assertEquals(1, Server.handleRequest(new Message(MessageType.LOGIN, ""), ""));
    }

    @Test
    public void testServerLogout() {
        assertEquals(1, Server.handleRequest(new Message(MessageType.LOGOUT, ""), ""));
    }

    @Test
    public void testJoinQueue(){
        ArrayList<Object> requestData = new ArrayList<>();
        requestData.add(user1); // register user
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game they want to join

        Message message = new Message(MessageType.JOIN_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user1.getUserID());

        assertTrue(result,"Joining queue should return true");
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
    public void testSendMove() throws Exception {
        // create and register sender and opponent
        User sender = RegisterUser.registerAccount("Sender", "sender@abc.com", "123456!");
        User opponent = RegisterUser.registerAccount("Opponent", "opponent@abc.com", "123456!");

        // login both users to associate them with ClientHandlers
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(sender);

        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(opponent);

        // simulate a match between sender and opponent
        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, sender, opponent);

        // create a move message
        String moveData = "move-X-at-0-0";
        Message moveMessage = new Message(MessageType.SEND_MOVE, moveData);

        // call Server.handleRequest with sender's user ID
        boolean result = Server.handleRequest(moveMessage, sender.getUserID());

        assertTrue(result, "SEND_MOVE should return true if the opponent is connected and received the move.");
    }


    @Test
    public void testSendChatMessage() throws Exception{
        // register sender and recipient
        User sender = RegisterUser.registerAccount("Sender", "sender@abc.com", "123456!");
        User recipient = RegisterUser.registerAccount("Recipient", "recipient@abc.com", "123456!");

        // add both to the server by logging them in
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(sender);

        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(recipient);

        // manually simulate a match (needed if message needs to reach known opponent)
        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, sender, recipient);

        // build a valid chat message
        HashSet<String> recipientIDs = new HashSet<>();
        recipientIDs.add(recipient.getUserID());
        Client.ChatMessage chat = new Client.ChatMessage(sender, "Hey there!", recipientIDs);

        // cast as a Message
        Message message = new Message(MessageType.SEND_CHAT_MESSAGE, chat);

        boolean result = Server.handleRequest(message, sender.getUserID());
        assertTrue(result, "SEND_CHAT_MESSAGE should return true when sent to online recipient.");
    }

    @Test
    public void getClientHandlerByID_validUserId_returnsClientHandler() {
        // register and log in user
        User user = RegisterUser.registerAccount("ValidUser", "valid@abc.com", "123456!");
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(user);

        // get client handler from the server
        ClientHandler handler = Server.getClientHandlerByID(user.getUserID());

        // it should not be null and contain the correct user
        assertNotNull(handler, "ClientHandler should be found for valid user ID.");
        assertEquals(user.getUserID(), handler.getUser().getUserID(), "Handler should match the logged-in user.");
    }

    @Test
    public void testOnlineUsersListContainsLoggedInUser() throws IOException {
//        List<String> onlineUsers = Server.getOnlineUsers();
//        assertTrue(onlineUsers.contains("Test"));


    }

    @Test
    public void testInvalidMessageType() {
        assertDoesNotThrow(() -> Server.handleRequest(new Message(null, ""), ""));
    }

    @Test
    public void testGetOnlineUsersNoUsers(){
        ArrayList<User> noUsers = new ArrayList<>();
        assertEquals(noUsers, Server.getOnlineUsers());
    }

    @Test
    public void testGetOnlineUsers(){
        Client.loginUser(user1);
        ArrayList<User> onlineUsers = Server.getOnlineUsers();
        ArrayList<User> expected = new ArrayList<>();
        expected.add(user1);
        assertEquals(expected, onlineUsers);
    }

    @Test
    public void revokeFriendRequestNoFriend(){
        Client.FriendRequest friendRequest = new Client.FriendRequest(user1.getUserID(), "123456789");
        Message message = new Message(MessageType.SEND_REVOKE_FRIEND_REQUEST, friendRequest);
        boolean response = Server.handleRequest(message, user1.getUserID());
        assertEquals(false, response);
    }

    @Test
    public void testRequestMatchUserError(){
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), "123123123", MatchManager.GameType.TIC_TAC_TOE);
        Message message = new Message(MessageType.MATCH_REQUEST, challengeRequest);
        boolean response = Server.handleRequest(message, user1.getUserID());
        assertEquals(false, response);
    }

    @Test
    public void testHandleRequest_ChallengePlayer_ValidTarget() {
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), user1.getUserID(), MatchManager.GameType.TIC_TAC_TOE);
        assertTrue(Client.challengePlayer(challengeRequest));
    }
    @Test
    public void handleRequest_sendFriendRequest_validTarget_sendsMessage() throws IOException, ClassNotFoundException {
        // Step 1: Log in both users
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(user1);
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(user2);


        Message message = new Message(MessageType.SEND_FRIEND_REQUEST, new Client.FriendRequest(user1.getUserID(), user2.getUserID() ));
        boolean response = Server.handleRequest(message, user1.getUserID());


        assertTrue(response, "Handle request should return true when the target user is online.");


        System.out.println("about to receive");
        Object received = user2ois.readObject();
        System.out.println("received sdhfjeksdf");
        assertTrue(received instanceof Message, "user2 should receive a Message object.");

        Message receivedMessage = (Message) received;
        assertEquals(MessageType.SEND_FRIEND_REQUEST, receivedMessage.type, "user2 should receive a SEND_FRIEND_REQUEST message.");
        assertEquals(user1, receivedMessage.data, "The data should contain user1 (the sender of the friend request).");
    }


    @Test
    public void handleRequest_endGame_validGameAndWinner_notifiesPlayers() throws IOException, ClassNotFoundException {
        String gameID = "test-game-id";
        String winnerID = user1.getUserID();
        ArrayList<Object> endGameData = new ArrayList<>();
        endGameData.add(gameID);
        endGameData.add(winnerID);

        Message message = new Message(MessageType.END_GAME, endGameData);
        user2oos.flush();

        Object responseObj = user2ois.readObject();
        assertTrue(responseObj instanceof Message);

        Message responseMessage = (Message) responseObj;

    }

}
