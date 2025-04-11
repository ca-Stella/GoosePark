package project.app.authentication;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.net.Client;
import project.net.Server;

import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class LogoutButtonTest extends ApplicationTest {
	LogoutButton controller;
	Stage stage;
	public static Thread serverThread;
	public static User user1;

	@BeforeAll
	static void logInUsers() throws IOException, InterruptedException {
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

	}

	@AfterAll
	static void logOutUsers() throws InterruptedException {
		try {
			user1.logOut();
		} catch (Exception e) {}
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
			stage.setScene(new Scene(new Button()));
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		AtomicReference<Object> button = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			button.set(new LogoutButton(stage).load());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(Button.class, button.get());
	}

	@Test
	void onLogout() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller = new LogoutButton(stage);
			controller.load();
			controller.onLogout();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertInstanceOf(LogInController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
		assertFalse(user1.getLoginStatus());
	}
}