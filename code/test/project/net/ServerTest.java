package project.net;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.*;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {
    public static Thread serverThread;
    public static User user;
    private static ServerSocket serverSocketTest;

    @BeforeAll
    public static void setup(){
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        user = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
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
        requestData.add(user); // register user
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game they want to join

        Message message = new Message(MessageType.JOIN_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user.getUserID());

        assertTrue(result,"Joining queue should return true");
    }

    @Test
    public void testLeaveQueue() {

        ArrayList<Object> requestData = new ArrayList<>();
        requestData.add(user);
        requestData.add(MatchManager.GameType.TIC_TAC_TOE); // add the game that we want to leave
        Message message = new Message(MessageType.JOIN_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user.getUserID());
        assertEquals(true, result);
        Message message1 = new Message(MessageType.LEAVE_QUEUE,requestData);
        boolean result1 = Server.handleRequest(message1,user.getUserID());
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
        Client.loginUser(user);
        ArrayList<User> onlineUsers = Server.getOnlineUsers();
        ArrayList<User> expected = new ArrayList<>();
        expected.add(user);
        assertEquals(expected, onlineUsers);
    }

    @Test
    public void revokeFriendRequestNoFriend(){
        Client.FriendRequest friendRequest = new Client.FriendRequest(user.getUserID(), "123456789");
        Message message = new Message(MessageType.SEND_REVOKE_FRIEND_REQUEST, friendRequest);
        boolean response = Server.handleRequest(message, user.getUserID());
        assertEquals(false, response);
    }

    @Test
    public void testRequestMatchUserError(){
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user.getUserID(), "123123123", MatchManager.GameType.TIC_TAC_TOE);
        Message message = new Message(MessageType.MATCH_REQUEST, challengeRequest);
        boolean response = Server.handleRequest(message, user.getUserID());
        assertEquals(false, response);
    }

    @Test
    public void testHandleRequest_ChallengePlayer_ValidTarget() {
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user.getUserID(), user.getUserID(), MatchManager.GameType.TIC_TAC_TOE);
        assertTrue(Client.challengePlayer(challengeRequest));
    }
    @Test
    public void handleRequest_sendFriendRequest_validTarget_sendsMessage() throws IOException {
        // Register sender and recipient
        User sender = RegisterUser.registerAccount("Sender", "sender@abc.com", "123456!");
        User recipient = RegisterUser.registerAccount("Recipient", "recipient@abc.com", "123456!");
       // serverSocketTest = new ServerSocket(PORT_TEST);  // added this line because i keep getting nullPointerException


        // Simulate logging in the sender
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(sender);

        // Simulate logging in the recipient
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        Client.loginUser(recipient);

        // Create a ClientHandler for the recipient and add it to the server
        Socket mocksocket = serverSocketTest.accept();
        ClientHandler recipientHandler = new ClientHandler(mocksocket);
        Server.clients.add(recipientHandler);


        Message message = new Message(MessageType.SEND_FRIEND_REQUEST, sender);
        boolean response = Server.handleRequest(message, sender.getUserID());
        assertTrue(response, "Handle request should return true when sent to online recipient.");
    }

}
