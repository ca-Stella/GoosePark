package project.net;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ClientHandlerTest {
    public static Thread serverThread;
    public static User user;
    public static ClientHandler clientHandler;

    @BeforeAll
    public static void setup() {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        while (!Client.connectToServer("127.0.0.1", Server.getServerPort())){

        }
        user = Database.readUserFromDBWithEmail("abc123@abc.ca");
        if (user == null) {
            user = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
        }
        LogInUser.login("abc123@abc.ca", "123456!");

    }

    @AfterAll
    public static void cleanup() {
        serverThread.interrupt();
    }

    @Test
    public void testClientHandlerLogin() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        clientHandler = Server.getClientHandlerByID(user.getUserID());
        assertNotNull(clientHandler);
    }

    @Test
    public void getUserAfterLogin() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        assertNull(clientHandler);
    }

    @Test
    public void testClientHandlerLogout() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        Client.sendRequestToServer(user, MessageType.LOGOUT);
        clientHandler= Server.getClientHandlerByID(user.getUserID());
        assertNull(clientHandler);
    }

//    @Test
//    public void getUserAfterLogout() {
//        Client.sendRequestToServer(user, MessageType.LOGIN);
//        Client.sendRequestToServer(user, MessageType.LOGOUT);
//        clientHandler= Server.getClientHandlerByID(user.getUserID());
//        assertNull(clientHandler);
//        assertNull(clientHandler.getUser());
//    }

    @Test
    public void handleRequest_loginValidUser_setsUserAndReturnsAck() { // need to double-check this
        clientHandler= Server.getClientHandlerByID(user.getUserID());
        assertNotNull(clientHandler);
        clientHandler.handleRequest(new Message(MessageType.LOGIN, user));
        assertEquals(clientHandler.getUser(), user); // test for setting user

        ArrayList<MessageType> testQueue= new ArrayList<>();
        testQueue.add(MessageType.ACKNOWLEDGEMENT);
        assertEquals(testQueue, Client.responseQueue.remove()); // test if returned Ack to client

    }

    @Test
    public void handleRequest_logoutUser_setsUserNullAndReturnsAck() { // need to double-check this
        clientHandler= Server.getClientHandlerByID("Test123");
        assertNotNull(clientHandler);
        clientHandler.handleRequest(new Message(MessageType.LOGIN, user));
        clientHandler.handleRequest(new Message(MessageType.LOGOUT, user));
        assertEquals(clientHandler.getUser(), null); // test for setting user to null

        ArrayList<MessageType> testQueue= new ArrayList<>();
        testQueue.add(MessageType.ACKNOWLEDGEMENT);
        assertEquals(Client.responseQueue, testQueue); // test if returned Ack to client
    }


    @Test
    public void testClientHandlerSendResponse() {
        String expected = "Hello, client!";
        Message testResponse = new Message(expected, MessageType.SYNCHRONOUS_RESPONSE);

        // server sends a response
        clientHandler.sendResponse(testResponse);

        // client picks it up via listenForResponses → handleResponse → responseQueue
        Object actual = null;
        try {
            actual = Client.sendRequestToServer(null, MessageType.SYNCHRONOUS_RESPONSE);
        } catch (Exception e) {
            fail("Failed to get response: " + e.getMessage());
        }

        assertNotNull(actual);
        assertEquals(expected, actual);
    }

    @Test
    public void testInvalidObjectHandling() {
        assertDoesNotThrow(() -> {
            Client.oos.writeObject("Totally not a Message");
            Client.oos.flush();
            // Client.listenForResponses() should just ignore this or fail methinks
        });
    }

    @Test
    public void testClientHandlerSendResponse() {
        clientHandler.sendResponse("Test response");
        // Make sure client gets response
    }

    @Test
    public void run_threadStarts_callsListenForRequests() {
        assertTrue(Client.loginUser(user));
        // retrieve the ClientHandler associated with the logged-in user's ID
        ClientHandler handler = Server.getClientHandlerByID(user.getUserID());
        // confirm that the handler exists and is listening
        assertNotNull(handler, "Handler should be created and listening.");
    }
    @Test
    public void sendResponse_validMessage_sendsWithoutError() {
        assertTrue(Client.loginUser(user));
        // retrieve the ClientHandler associated with the logged-in user's ID
        clientHandler = Server.getClientHandlerByID(user.getUserID());
        assertNotNull(clientHandler, "ClientHandler should not be null after login");
        // create test message to send
        Message msg = new Message(MessageType.ACKNOWLEDGEMENT, "Hello world!");
        // assert that calling sendResponse does not throw any exceptions
        assertDoesNotThrow(() -> clientHandler.sendResponse(msg));
    }


    @Test
    public void testListenForRequests_MalformedRequest() {
        assertEquals(Boolean.FALSE, Client.sendRequestToServer(null, MessageType.LOGIN));
    }

    @Test
    public void testSendResponse_SocketClosed() {
        Client.disconnect();
        assertDoesNotThrow(() -> {
            clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, "Test"));
        });
    }
}
