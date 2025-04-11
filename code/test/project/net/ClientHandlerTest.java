package project.net;


import org.junit.jupiter.api.*;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ClientHandlerTest {
    public static Thread serverThread;
    public static User user;
    public static ClientHandler clientHandler;

    @BeforeAll
    public static void setup() throws InterruptedException {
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
        user = Database.readUserFromDBWithEmail("abc123@abc.ca");
        if (user == null) {
            user = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
        }
//        LogInUser.login("abc123@abc.ca", "123456!");

    }
    @BeforeEach
    public void beforeeach(){
        LogInUser.login("abc123@abc.ca", "123456!");
        System.out.println("LOGINNNNNNNNNNNN");
    }
    @AfterEach
    public void aa(){
        user.logOut();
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
    public void testClientHandlerLogin() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        clientHandler = Server.getClientHandlerByID(user.getUserID());
        assertNotNull(clientHandler);
    }

    @Test
    public void getUserAfterLogin() {
//        Client.sendRequestToServer(user, MessageType.LOGIN);
        System.out.println(clientHandler + "AHHHHHH");
        assertEquals(clientHandler, Server.getClientHandlerByID(user.getUserID()));
    }

    @Test
    public void testClientHandlerLogout() {
        Client.sendRequestToServer(user, MessageType.LOGIN);
        assertNotNull(Server.getClientHandlerByID(user.getUserID()));
        Client.sendRequestToServer(user, MessageType.LOGOUT);
        assertNull(Server.getClientHandlerByID(user.getUserID()));
    }

    @Test
    public void handleRequest_loginValidUser_setsUserAndReturnsAck() { // need to double-check this
        System.out.println(clientHandler + "AAAAAAAaa");
        clientHandler= Server.getClientHandlerByID(user.getUserID());
//        assertNotNull(clientHandler);
//        clientHandler.handleRequest(new Message(MessageType.LOGIN, user));
        assertEquals(clientHandler.getUser(), user); // test for setting user

    }

    @Test
    public void handleRequest_logoutUser_setsUserNull() {
        clientHandler= Server.getClientHandlerByID(user.getUserID());
        assertNotNull(clientHandler);
        clientHandler.handleRequest(new Message(MessageType.LOGOUT, user));
        assertNull(clientHandler.getUser()); // test for setting user to null
    }


    @Test
    public void testClientHandlerSendResponse1() {
        clientHandler= Server.getClientHandlerByID(user.getUserID());
        String expected = "Hello, client!";
        Message testResponse = new Message( MessageType.SYNCHRONOUS_RESPONSE, expected);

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

//    @Test
//    public void testClientHandlerSendResponse() {
//        clientHandler.sendResponse("Test response");
//        // Make sure client gets response
//    }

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
        assertEquals(false, Client.sendRequestToServer(null, MessageType.LOGIN));
    }

//    @Test
//    public void testSendResponse_SocketClosed() {
//        Client.disconnect();
//        assertDoesNotThrow(() -> {
//            clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, "Test"));
//        });
//    }
}
