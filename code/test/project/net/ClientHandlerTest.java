package project.net;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;

import static org.junit.jupiter.api.Assertions.assertNotNull;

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
        clientHandler = Server.getClientHandler("Test");
        assertNotNull(clientHandler);
    }

    @Test
    public void testClientHandlerSendResponse() {
        clientHandler.sendResponse("Test response", MessageType.SEND_MOVE);
        // Make sure client gets response
    }
}
