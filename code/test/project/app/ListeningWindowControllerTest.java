package project.app;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.games.GameSelectMenuController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Server;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ListeningWindowControllerTest extends ApplicationTest {
	MainMenuController controller;
	Stage stage;
	public static Thread serverThread;
	public static User user1;
	public static User user2;
	public static Socket user2Socket;
	public static ObjectInputStream user2ois;
	public static ObjectOutputStream user2oos;
	private static ServerSocket serverSocketTest;

	@BeforeAll
	static void logInUsers() throws IOException, InterruptedException {
		TestController.createFXML("games/test.fxml");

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
		}user1 = Database.readUserFromDBWithEmail("abc123@abc.ca");
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
		}
		LogInUser.login("abc123@abc.ca", "123456!");
		user2 = Database.readUserFromDBWithEmail("abc456@abc.ca");
		LogInUser.login("abc123@abc.ca", "123456!");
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

	@AfterAll
	static void logOutUsers() throws IOException, InterruptedException {
		user1.logOut();
		TestController.deleteFXML("games/test.fxml");

		Server.stopServer(); // cleanly stop server

		// Connect dummy socket to unblock `accept()`
		try (Socket dummy = new Socket("127.0.0.1", Server.getServerPort())) {
			// just triggers `accept()` to exit
		} catch (IOException ignored) {}

		serverThread.join(3000);
		System.out.println("Server shutdown complete.");
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new MainMenuController(stage);
			controller.start();
			latch.countDown();
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await();
	}

	@Test
	void update() throws InterruptedException {
		CountDownLatch latch1 = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.update(new Message(MessageType.CHALLENGE_PLAYER, new Client.ChallengeRequest(user1.getUserID(), user2.getUserID(), MatchManager.GameType.TIC_TAC_TOE)));
			latch1.countDown();
		});

		assertTrue(latch1.await(5, TimeUnit.SECONDS));

		CountDownLatch latch2 = new CountDownLatch(1);

		Platform.runLater(() -> {
			// this should pop up a dialog
			controller.update(new Message(MessageType.CHALLENGE_PLAYER, new Client.ChallengeRequest(user2.getUserID(), user1.getUserID(), MatchManager.GameType.TIC_TAC_TOE)));
			latch2.countDown();
		});

		assertFalse(latch2.await(5, TimeUnit.SECONDS));

		CountDownLatch latch3 = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.update(new Message(MessageType.CANCEL_CHALLENGE_REQUEST, new Client.ChallengeRequest(user2.getUserID(), user1.getUserID(), MatchManager.GameType.TIC_TAC_TOE)));
			latch3.countDown();
		});

		assertTrue(latch3.await(5, TimeUnit.SECONDS));
	}

	@Test
	void switchWindow() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(MainMenuController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.switchWindow(new MainMenuController(stage));
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertNotEquals(controller, actualController.get());
	}
}