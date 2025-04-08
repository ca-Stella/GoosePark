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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {
    public static Thread serverThread;
    public static User user;
    private static final int PORT_TEST = 5000;
    private static ServerSocket serverSocketTest;

    @BeforeAll
    public static void setup() {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        Client.connectToServer("127.0.0.1", 5000);
    }

    @AfterAll
    public static void cleanup() {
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

        Message message = new Message(MessageType.LEAVE_QUEUE,requestData);
        boolean result = Server.handleRequest(message,user.getUserID());

        assertTrue(result,"Leaving queue should return true");

    }

    @Test
    public void testSendMove() throws Exception{
        // create an opponent
        User opponent = RegisterUser.registerAccount("Opponent", "opponent@abc.com", "123456!");
        Client.connectToServer("127.0.0.1", 5000);
        Client.loginUser(opponent);
        Client.loginUser(user);

        // manually simulate a match between them
        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user, opponent);

        // prepare move data
        String moveData = "move-X-at-0-0";
        Message moveMessage = new Message(MessageType.SEND_MOVE, moveData);

        boolean result = Server.handleRequest(moveMessage, user.getUserID());

        assertTrue(result, "SEND_MOVE should return true if opponent receives the move.");
    }

    @Test
    public void testSendChatMessage() throws Exception{
        User opponent = RegisterUser.registerAccount("ChatMate", "chatmate@abc.com", "123456!");
        Client.connectToServer("127.0.0.1", 5000);
        Client.loginUser(opponent);
        Client.loginUser(user);

        Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user, opponent);

        HashSet<String> recipientIDs = new HashSet<>();
        recipientIDs.add(opponent.getUserID());

        // prepare chat message
        Client.ChatMessage chat = new Client.ChatMessage(user, "Hello!", recipientIDs);
        Message chatMessage = new Message(MessageType.SEND_CHAT_MESSAGE, chat);

        boolean result = Server.handleRequest(chatMessage, user.getUserID());

        assertTrue(result, "SEND_CHAT_MESSAGE should return true if opponent receives the message.");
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



}
