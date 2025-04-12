package project.app.profile;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class SquareProfileButtonTest extends ApplicationTest {
	SquareProfileButton controller;
	Stage stage;
	static User user;

	@BeforeAll
	static void logInUsers() {
			user = Database.readUserFromDBWithEmail("player1@example.com");
		if (user == null) {
			user = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
		}
		assertNotNull(user);
		LogInUser.login("player1@example.com", "password!123");
	}

	@AfterAll
	static void logOutUsers() {
		user.logOut();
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
		AtomicReference<Object> nullButton = new AtomicReference<>();
		AtomicReference<Object> userButton = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			nullButton.set(new SquareProfileButton(stage, null).load());
			userButton.set(new SquareProfileButton(stage, user).load());
			latch.countDown();
		});

		latch.await();

		assertInstanceOf(Button.class, nullButton.get());
		assertInstanceOf(Button.class, userButton.get());
	}

	@Test
	void onViewProfile() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller = new SquareProfileButton(stage, null);
			controller.load();
			assertThrows(NullPointerException.class, () -> controller.onViewProfile());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));

		CountDownLatch finalLatch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller = new SquareProfileButton(stage, user);
			controller.load();
			controller.onViewProfile();
			actualController.set((AbstractController) stage.getScene().getUserData());
			finalLatch.countDown();
		});

		assertTrue(finalLatch.await(5, TimeUnit.SECONDS));
		assertInstanceOf(ProfileController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void disable() throws InterruptedException {
		SquareProfileButton controller = new SquareProfileButton(stage, null);

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			assertInstanceOf(Button.class, controller.load());
			latch.countDown();
		});

		latch.await();

		assertDoesNotThrow(controller::disable);
	}
}