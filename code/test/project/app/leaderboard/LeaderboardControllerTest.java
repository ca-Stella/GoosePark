package project.app.leaderboard;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.app.games.GameOverController;
import project.data.authentication.*;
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
import static org.junit.jupiter.api.Assertions.assertNotNull;

class LeaderboardControllerTest extends ApplicationTest {
	LeaderboardController controller;
	Stage stage;
	public static Thread serverThread;
	public static User user1;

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

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new LeaderboardController(stage);
			controller.start();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		AtomicReference<Object> node = new AtomicReference<>();

		Platform.runLater(() -> {
			node.set(new LeaderboardController(stage).load());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertNotNull(node);
	}

	@Test
	void refreshTable() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.refreshTable();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onFriendsPressed() throws InterruptedException {
		// connect to server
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

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onFriendsPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onGlobalPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onGlobalPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onAllGamesPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onAllGamesPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onC4Pressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onC4Pressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onChessPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onChessPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onTTTPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onTTTPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onEloPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onEloPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onWinPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onWinPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onWinRatePressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onWinRatePressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onSortPressed() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onSortPressed();
			controller.onSortPressed();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onBackButton() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(LeaderboardController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onBackButton();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(MainMenuController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}
}