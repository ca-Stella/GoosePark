package project.net;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.authentication.exceptions.InvalidEmailException;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.SynchronousQueue;

import static org.junit.jupiter.api.Assertions.*;


public class ClientTest {

    public static Thread serverThread;
    public static User user1;
    public static User user2;
    public static Socket user2Socket;
    public static ObjectInputStream user2ois;
    public static ObjectOutputStream user2oos;
    private static ServerSocket serverSocketTest;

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

    ///  does this work or does this need to be deleted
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
    public void connectToServerAlreadyConnected() {
        assertFalse(Client.connectToServer("127.0.0.1", Server.getServerPort())); // attempt to connect when already connected

    }

    @Test
    public void sendValidRequestToServer() {
        Object response = Client.sendRequestToServer(user1, MessageType.LOGIN);
        assertEquals(Boolean.TRUE, response);
    }

    @Test
    public void clientLoginValidUser() {
        assertTrue(Client.loginUser(user1));
        assertEquals(Client.getUser(), user1);
    }

    @Test
    public void clientLogoutValidUser() {
        Client.loginUser(user1);
        assertTrue(Client.logoutUser());
    }

//    @Test
//    public void handleSyncronousResponse() {
//        Object data = new Object();
//        Client.handleResponse(new Message(MessageType.SYNCHRONOUS_RESPONSE, data));
//        SynchronousQueue<Object> testResponseQueue = new SynchronousQueue<>();
//        testResponseQueue.add(data);
//        assertEquals(Client.responseQueue, testResponseQueue);
//    }

    @Test
    public void addRemoveObserver() {
        Observer observer = new TestObserver(new Object()); // use test observer
        Client.addObserver(observer); // should add to observerList
        ArrayList<Observer> testObserverList = new ArrayList<>();
        testObserverList.add(observer); // only one observer
        assertEquals(Client.observerList, testObserverList);

        Client.removeObserver(observer); // should remove from observerList
        testObserverList.remove(observer);
        assertEquals(Client.observerList, testObserverList);
    }

    @Test
    public void addExistingObserver() {
        Observer observer = new TestObserver(new Object()); // use test observer
        Client.addObserver(observer);
        Client.addObserver(observer); // second observer should not add to observerList
        ArrayList<Observer> obsList = new ArrayList<>();
        obsList.add(observer);
        assertEquals(Client.observerList, obsList);
        Client.removeObserver(observer); // remove observer to reset state for other tests
    }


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
        assertThrows(InvalidEmailException.class, () -> {
            Client.sendEmail(recipient, subject, body);
        });
    }


//    @Test
//    public void handleResponse_validResponse_doesNotThrow() {
//        assertDoesNotThrow(() -> {
//            Client.handleResponse(new Object(), MessageType.DEFAULT);
//        });
//    }

    @Test
    public void removeFriendRequest(){
        Client.FriendRequest friendRequest = new Client.FriendRequest(user1.getUserID(), "12321");
        boolean response = Client.removeFriendRequest(friendRequest);
        assertEquals(false, response);
    }
    @Test
    public void joinQueueSuccessful(){
        boolean response = Client.joinQueue(user1, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(true, response);
        Client.leaveQueue(user1, MatchManager.GameType.TIC_TAC_TOE); // leave queue to reset state for other tests
    }
    @Test
    public void leaveQueueUnsuccessful(){
        boolean response = Client.leaveQueue(user1, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(false, response);
    }
    @Test
    public void leaveQueueSuccessful(){
        boolean join = Client.joinQueue(user1, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(true, join);
        boolean leave = Client.leaveQueue(user1, MatchManager.GameType.TIC_TAC_TOE);
        assertEquals(true, leave);
    }
    @Test
    public void matchRequestUnsuccessful(){
        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(),"123123", MatchManager.GameType.TIC_TAC_TOE);
        boolean response = Client.createMatchRequest(challengeRequest);
        assertEquals(false, response);
    }

    @Test
    public void sendChatMessage_validMessage_returnsTrue() {
        // register and connect sender
        Client.loginUser(user1);

        // create chat message
        HashSet<String> recipients = new HashSet<>();
        recipients.add(user2.getUserID());

        Client.ChatMessage chat = new Client.ChatMessage(user1.getUserID(), user1.getUsername(), "hey dawg!", recipients);

        // send message
        boolean result = Client.sendChatMessage(chat);

        assertTrue(result, "Chat message should be successfully sent to recipient");
    }

    @Test
    public void endGame_validGameAndWinner_returnsTrue() throws Match.GameIDExistsException, Match.InvalidStateException, Match.GameIDExistsException {
        // Arrange: Create a dummy match with 2 users
        String winnerID = user1.getUserID();

        ArrayList<User> players = new ArrayList<>();
        players.add(user1);
        players.add(user2);

        // Add the match to the matchManager

        System.out.println("yes daddy");
        String match = Server.matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2);
        System.out.println("yes daddy");

        Server.matchManager.getMatch(match).startMatch();

        boolean result = Server.endGame(match, winnerID); // requires endGame to be package-private

        // Assert: Should return true when successful
        assertTrue(result, "endGame should return true for a valid match and winner.");
    }
    @Test
    public void sendFriendRequest_validRequest_returnsTrue() {
        Client.loginUser(user1);
        Client.loginUser(user2);

        Client.FriendRequest friendRequest = new Client.FriendRequest(user1.getUserID(), user2.getUserID());
        boolean result = Client.sendFriendRequest(friendRequest);

        assertTrue(result, "sendFriendRequest should return true for a valid friend request.");
    }
    @Test
    public void challengePlayer_validChallenge_returnsTrue(){
        Client.loginUser(user1);
        Client.loginUser(user2);

        Client.ChallengeRequest challengeRequest = new Client.ChallengeRequest(user1.getUserID(), user2.getUserID(), MatchManager.GameType.TIC_TAC_TOE);


        boolean result = Client.challengePlayer(challengeRequest);


        assertTrue(result, "challengePlayer should return true for a valid challenge request.");
    }
    @Test
    public void getOnlineUsers_serverResponds_returnsUserList() {
        Client.loginUser(user1);

        ArrayList<User> onlineUsers = Client.getOnlineUsers();

        assertNotNull(onlineUsers, "Online users list should not be null.");
        assertTrue(onlineUsers.contains(user1), "Online users list should contain user1.");
    }
    @Test
    public void handleRequest_otherMessageTypes_callsServerHandleRequest(){

    }

}
