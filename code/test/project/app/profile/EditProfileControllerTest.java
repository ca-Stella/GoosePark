package project.app.profile;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.TestController;
import project.app.matchmaking.InQueueController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Server;

import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;


class EditProfileControllerTest extends ApplicationTest {
	Stage stage;

	static User user1;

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
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
		}
		assertNotNull(user1);
		LogInUser.login("player1@example.com", "password!123");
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
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		// Create a latch to wait for the Platform.runLater to finish
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			latch.countDown();  // Count down the latch when done
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			EditProfileController dialog = new EditProfileController(stage);
			dialog.showAndWait();
			latch.countDown();
		});

		assertFalse(latch.await(3, TimeUnit.SECONDS));
	}

	@Test
	void onSelectAvatar() {
	}

	@Test
	void onResetPassword() {
	}

	@Test
	void onSave() {
	}

	@Test
	void onReset() {
	}

	@Test
	void onCancel() {
	}
}