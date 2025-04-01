package project.net;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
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
        user = RegisterUser.registerAccount("Test", "", "");
        Client.connectToServer("127.0.0.1", 5000);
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
    public void testClientHandlerSendResponse() throws Exception {
        Message testResponse = new Message("Hello, client!", MessageType.SEND_MOVE);
        clientHandler.sendResponse(testResponse);

        // should probably add getSocket method in Client to see if the client actually receives whatever we r sending
        /*public static Socket getSocket() {
            return socket;
        }
        can probably look like that
        */
        ObjectInputStream clientInput = new ObjectInputStream(Client.getSocket().getInputStream());
        Object response = clientInput.readObject();

        assertTrue(response instanceof Message);
        assertEquals("Hello, client!", ((Message) response).data);
    }

    @Test
    public void testInvalidObjectHandling() {
        assertDoesNotThrow(() -> {
            ObjectOutputStream oos = new ObjectOutputStream(Client.getSocket().getOutputStream());
            oos.writeObject("Not a message");
            oos.flush();
        });
    }

    @Test
    public void testClientHandlerThreadStart() throws InterruptedException {
        ClientHandler handler = new ClientHandler(Client.getSocket());
        Thread handlerThread = new Thread(handler);
        handlerThread.start();
        // this just gives it a moment to yk load and stuff
        Thread.sleep(100);
        assertTrue(handlerThread.isAlive());
    }

    @Test
    public void testClientHandlerSendResponse() {
        clientHandler.sendResponse("Test response");
        // Make sure client gets response
    }
}
