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

import static org.junit.jupiter.api.Assertions.*;

public class ClientHandlerTest {
    public static Thread serverThread;
    public static User user;
    public static ClientHandler clientHandler;

    @BeforeAll
    public static void setup() {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        user = Database.readUserFromDBWithEmail("abc123@abc.ca");
        if (user == null) {
            user = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
        }
        LogInUser.login("abc123@abc.ca", "123456!");
        Client.connectToServer("127.0.0.1", Server.getServerPort());
    }

    @AfterAll
    public static void cleanup() {
        serverThread.interrupt();
    }

    @Test
    public void testClientHandlerLogin() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        clientHandler = Server.getClientHandlerByID("Test");
        assertNotNull(clientHandler);
    }

    @Test
    public void testClientHandlerLogout() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        Client.sendRequestToServer(null, MessageType.LOGOUT);
        ClientHandler handler = Server.getClientHandlerByID("Test");
        assertNull(handler.getUser());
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
        User newUser = RegisterUser.registerAccount("testdude", "testerdude@abc.com", "Password!");
        assertTrue(Client.loginUser(newUser));
        ClientHandler handler = Server.getClientHandlerByID(newUser.getUserID());
        assertNotNull(handler, "Handler should be created and listening.");
    }
    @Test
    public void sendResponse_validMessage_sendsWithoutError() {
        Message msg = new Message(MessageType.ACKNOWLEDGEMENT, "Hello test!");
        // no error encountered!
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
