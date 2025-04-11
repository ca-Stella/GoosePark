package project.app.profile;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.app.authentication.LogInController;
import project.app.leaderboard.LeaderboardController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ProfileControllerTest extends ApplicationTest {
	ProfileController controller;
	Stage stage;
	static User user1;
	static User user2;

	@BeforeAll
	static void logInUsers() {
		user1 = Database.readUserFromDBWithEmail("player1@example.com");
		user2 = Database.readUserFromDBWithEmail("player2@example.com");
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
			user2 = RegisterUser.registerAccount("player2", "player2@example.com", "password!123");
		}
		assertNotNull(user1);
		LogInUser.login("player1@example.com", "password!123");
	}

	@AfterAll
	static void logOutUsers() {
		user1.logOut();
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new ProfileController(stage, user1);
			controller.start();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		AtomicReference<Object> online = new AtomicReference<>();
		AtomicReference<Object> offline = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			online.set(new ProfileController(stage, user1).load());
			offline.set(new ProfileController(stage, user2).load());
			latch.countDown();
		});

		latch.await();

		assertNotNull(online.get());
		assertNotNull(offline.get());
	}

	@Test
	void onEditProfile() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			assertThrows(NullPointerException.class, () -> controller.onEditProfile());
			latch.countDown();  // Count down the latch when done
		});

//		assertFalse(latch.await(3, TimeUnit.SECONDS));
	}

	@Test
	void onRejectFriendRequest() {
	}

	@Test
	void onSendFriendRequest() {
	}

	@Test
	void onAddFriend() {
	}

	@Test
	void onRemoveFriend() {
	}

	@Test
	void onLogOut() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(ProfileController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onLogOut();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(LogInController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void onBackButton() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(ProfileController.class, actualController.get());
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