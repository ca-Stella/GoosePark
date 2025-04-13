package project.app.games.connect_four;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.games.chess.ChessController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Client;
import project.net.Server;

import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class Connect4ControllerTest extends ApplicationTest {
	Connect4Controller controller;
	Stage stage;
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

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			players = new ArrayList<>(List.of(user1, user2));
			Match match = new Match("gameid", players);
			controller = new Connect4Controller(stage, match);
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await(5, TimeUnit.SECONDS);
	}

	@Test
	void generateGame() {
	}

	@Test
	void initialize() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			assertNotNull(controller.load());
			latch.countDown();  // Count down the latch when done
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await(5, TimeUnit.SECONDS);
	}

	@Test
	void gravityChipButtonPressed() {
	}

	@Test
	void bombChipButtonPressed() {
	}

	@Test
	void defaultChipButtonPressed() {
	}

	@Test
	void setUI() {
	}

	@Test
	void spinButtonPressed() {
	}

	@Test
	void chekEndGame() {
	}

	@Test
	void testing() {
	}

	@Test
	void update() {
	}
}