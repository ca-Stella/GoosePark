package project.app.games;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.app.TestController;
import project.app.authentication.LogInController;
import project.app.profile.ProfileController;
import project.data.authentication.*;
import project.data.matchmaking.Match;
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
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class AbstractGameControllerTest extends ApplicationTest {
	AbstractGameController controller;
	Stage stage;
	Match match;
	public static Thread serverThread;
	public static User user1;
	public static User user2;
	public static Socket user2Socket;
	public static ObjectInputStream user2ois;
	public static ObjectOutputStream user2oos;
	private static ServerSocket serverSocketTest;

	static class TestGameController extends AbstractGameController {

		/**
		 * @param stage
		 * @param gameFXMLPath the name of the FXML file for the game GUI
		 * @param match        The game match
		 */
		public TestGameController(Stage stage, String gameFXMLPath, Match match) {
			super(stage, gameFXMLPath, match);
		}

		@Override
		protected void initialize() {}
	}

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
	void setUp() throws InterruptedException, Match.GameIDExistsException {
		WaitForAsyncUtils.waitForFxEvents();
		match = new Match("not null", new ArrayList<>(List.of(user1, user2)), 0);
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new TestGameController(stage, "test.fxml", match);
			controller.start();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void connect() throws InterruptedException {
		AtomicReference<Object> game = new AtomicReference<>();

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			game.set(controller.load());
			latch.countDown();
		});

		latch.await();
		assertNotNull(game);

		assertThrows(AssertionError.class, () -> new TestGameController(stage, "bad-path", match));
	}

	@Test
	void update() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(AbstractGameController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.update(new Message(MessageType.END_GAME, new GameData(GameData.GameResult.DRAW, match.getGameID(), 0, user2.getUserID())));
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(GameOverController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void endGame() {
		assertDoesNotThrow(() -> controller.endGame(null));
		assertDoesNotThrow(() -> controller.endGame(user2));
	}

	@Test
	void onForfeit() {
		assertDoesNotThrow(controller::onForfeit);
	}

	@Test
	void switchTurn() {
		assertDoesNotThrow(controller::switchTurn);
		assertDoesNotThrow(controller::switchTurn);
	}

	@Test
	void isPlayersTurn() {
		assertTrue(controller.isPlayersTurn());
		controller.switchTurn();
		assertFalse(controller.isPlayersTurn());
	}

	@Test
	void getGameResource() {
		assertEquals(TestGameController.class.getResource("test.fxml"), controller.getGameResource());
	}

	@Test
	void getOpponent() {
		assertEquals(user2, controller.getOpponent());
	}

	@Test
	void getGameID() {
		assertEquals("not null", controller.getGameID());
	}

	@Test
	void getMatch() {
		assertEquals(match, controller.getMatch());
	}
}