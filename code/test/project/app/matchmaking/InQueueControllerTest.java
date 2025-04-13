package project.app.matchmaking;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.app.games.AbstractGameController;
import project.app.games.GameSelectMenuController;
import project.app.games.chess.ChessController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Server;

import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;


class InQueueControllerTest extends ApplicationTest {

	Stage stage;
	InQueueController controller;

	MatchManager matchManager;

	static User user1;
	static User user2;
	static ArrayList<User> players;

	public static Thread serverThread;

	@BeforeAll
	static void logInUsers() throws InterruptedException {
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
		user1 = Database.readUserFromDBWithEmail("player1@example.com");
		user2 = Database.readUserFromDBWithEmail("player2@example.com");
		players = new ArrayList<>();
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
			user2 = RegisterUser.registerAccount("player2", "player2@example.com", "password!123");
		}
		assertNotNull(user1);
		LogInUser.login("player1@example.com", "password!123");

		players.add(user1);
		players.add(user2);
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			controller = new InQueueController(stage, MatchManager.GameType.CHESS);
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		latch.await();
		matchManager = new MatchManager();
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
		user1.logOut();
		user2.logOut();
	}

	@Test
	void connect() {
		assertNotNull(controller.load());
	}

	@Test
	void updateChess() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());

		Message chessMessage = new Message(MessageType.MATCH_CREATED, new Match(matchManager.createMatch(MatchManager.GameType.CHESS, user1, user2), players));

		CountDownLatch latch = new CountDownLatch(1);
		Platform.runLater(() -> {
			controller.update(chessMessage);
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		latch.await(5, TimeUnit.SECONDS);

		assertInstanceOf(ChessController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void updateC4() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());

		Message c4Message = new Message(MessageType.MATCH_CREATED, new Match(matchManager.createMatch(MatchManager.GameType.CONNECT4, user1, user2), players));

		CountDownLatch latch = new CountDownLatch(1);
		Platform.runLater(() -> {
			controller.update(c4Message);
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		latch.await(5, TimeUnit.SECONDS);

		assertInstanceOf(Connect4Controller.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void updateTTT() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());

		Message tttMessage = new Message(MessageType.MATCH_CREATED, new Match(matchManager.createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2), players));

		CountDownLatch latch = new CountDownLatch(1);
		Platform.runLater(() -> {
			controller.update(tttMessage);
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		latch.await(5, TimeUnit.SECONDS);

		assertInstanceOf(TicTacToeController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}


	@Test
	void onCancel() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());

		CountDownLatch latch = new CountDownLatch(1);
		Platform.runLater(() -> {
			controller.onBack();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		latch.await(5, TimeUnit.SECONDS);

		assertInstanceOf(GameSelectMenuController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}
}