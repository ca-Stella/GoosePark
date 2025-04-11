package project.app.profile;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;


class ProfileSearchResultTest extends ApplicationTest {
	ProfileSearchResult controller;
	Stage stage;

	static User user1;

	@BeforeAll
	static void logInUsers() {
		user1 = Database.readUserFromDBWithEmail("player1@example.com");
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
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
			controller = new ProfileSearchResult(stage, user1);
			controller.start();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		AtomicReference<Object> node = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			node.set(new ProfileSearchResult(stage, user1).load());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertNotNull(node.get());
	}

	@Test
	void onClicked() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(ProfileSearchResult.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onClicked();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(ProfileController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

}