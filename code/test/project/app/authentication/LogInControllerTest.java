package project.app.authentication;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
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
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class LogInControllerTest extends ApplicationTest {
	LogInController controller;
	Stage stage;
	public static Thread serverThread;
	public static User user1;

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new LogInController(stage);
			controller.start();
			latch.countDown();
		});

		latch.await();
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
	void connect() throws InterruptedException {
		AtomicReference<Object> node = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			node.set(new LogInController(stage).load());
			latch.countDown();
		});

		latch.await();

		assertNotNull(node.get());
	}

	@Test
	void registerStatus() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			LogInController registerBefore = new LogInController(stage);
			registerBefore.registerStatus("status message");
			registerBefore.load();

			LogInController registerAfter = new LogInController(stage);
			registerAfter.load();
			registerAfter.registerStatus("status message");
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onLogin() throws InterruptedException {
		// try logging in without connecting to server
		Platform.runLater(() -> {
			assertDoesNotThrow(controller::onLogin);
		});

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
		user1 = Database.readUserFromDBWithEmail("locked123@abc.ca");
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("Locked123", "locked123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
		} else {
			assumeTrue(user1.getLoginStatus(), "Skipping test: user is locked");
		}

		Platform.runLater(() -> {
			controller.onLogin();
			controller.onLogin();
			controller.onLogin();
			controller.onLogin();
			// should lock the account here
			controller.onLogin();
		});
	}

	@Test
	void onSignUp() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onSignUp();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(SignUpController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void onForgotPassword() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onForgotPassword();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(ForgotPasswordController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}
}