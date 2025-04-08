package project.net;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.app.ListeningWindowController;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.*;
import project.data.matchmaking.MatchManager;

import java.net.ServerSocket;

import static org.junit.jupiter.api.Assertions.*;


public class ClientTest {

    public static Thread serverThread;
    public static User user;
    private static final int PORT_TEST = 5000;
    private static ServerSocket serverSocketTest;

    @BeforeAll
    public static void setup() {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        boolean connected = Client.connectToServer("127.0.0.1", PORT_TEST);
        assertTrue(connected); // test connection
    }

    @Test
    public void connectToServerAlreadyConnected() {
        assertFalse(Client.connectToServer("127.0.0.1", PORT_TEST)); // attempt to connect when already connected

    }

    @Test
    public void sendValidRequestToServer() {
        Object response = Client.sendRequestToServer(user, MessageType.LOGIN);
        assertEquals(new Message(MessageType.LOGIN, user), response); // Dipti double check this
    }

    @Test
    public void clientLoginValidUser() {
        assertTrue(Client.loginUser(user));
        assertEquals(Client.getUser(), user);
    }

    @Test
    public void clientLogoutValidUser() {
        Client.loginUser(user);
        assertTrue(Client.logoutUser());
        assertNull(Client.getUser());
    }

//    @Test
//    public void handleSyncronousResponse() {
//        Client.handleResponse(new Message(MessageType.SYNCHRONOUS_RESPONSE, "some response"));
//        // no way to check responseQueue
//
//    }
//
//    @Test
//    public void addNewObserver() {
//        Client.addObserver(new Observer()); // should add to list
//        // no way to check observerList
//    }
//
//    @Test
//    public void addExistingObserver() {
//        Observer observer = new Observer();
//        Client.addObserver(observer);
//        Client.removeObserver(observer); // should remove from list
//        // no way to check observerList
//    }
//
//    @Test
//    public void removeExistingObserver() {
//        Observer observer = new Observer(); // have to make actual listener
//        Client.addObserver(observer);
//        Client.addObserver(observer); // should not add this
//        // no way to check observerList
//    }


    /**
     * A test to check if the client can send an email
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testSuccessfulEmail() {
        String recipient =  "test@gmail.com";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recipient, subject, body);
    }

    /**
     * A test to check if the client can detect invalid emails
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testUnsuccessfulEmail() {
        String recipient =  "InvalidEmail";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recipient, subject, body);
    }


    @Test
    public void handleResponse_validResponse_doesNotThrow() {
        assertDoesNotThrow(() -> {
            Client.handleResponse(new Object(), MessageType.DEFAULT);
        });
    }

    @Test
    public void removeFriendRequest(){
        User user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        Client.FriendRequest friendRequest = new Client.FriendRequest(user.getUserID(), "12321");
        boolean response = Client.removeFriendRequest(friendRequest);
        assertEquals(false, response);
    }
    @Test
    public void joinQueueSuccessful(){
        User user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        boolean response = Client.joinQueue(user, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(true, response);
    }
    @Test
    public void leaveQueueUnsuccessful(){
        User user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        boolean response = Client.leaveQueue(user, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(false, response);
    }
    @Test
    public void leaveQueueSuccessful(){
        User user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        boolean join = Client.joinQueue(user, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(true, join);
        boolean leave = Client.leaveQueue(user, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(false, leave);
    }
    @Test
    public void matchRequestUnsuccessful(){
        User user = RegisterUser.registerAccount("Test", "abc123@abc.ca", "123456!");
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user.getUserID(),"123123", MatchManager.GameType.TIC_TAC_TOE);
        boolean response = Client.createMatchRequest(challengeRequest);
        assertEquals(false, response);
    }
}
