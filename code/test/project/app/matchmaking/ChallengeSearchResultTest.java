package project.app.matchmaking;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.util.WaitForAsyncUtils;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.util.concurrent.CountDownLatch;


import org.testfx.framework.junit5.ApplicationTest;
import project.data.authentication.LogInUser;

import static org.junit.jupiter.api.Assertions.*;


class ChallengeSearchResultTest extends ApplicationTest {
	ChallengeSearchResult controller;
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
			controller = new ChallengeSearchResult(stage, user1, MatchManager.GameType.CHESS);
			controller.start();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() {
		assertEquals(controller.profileName.getText(), "player1");
	}

	@Test
	void onClicked() {
		assertFalse(controller.resultHBox.getStyleClass().contains("selected-challenge-result"));
		controller.onClicked(null);
		assertTrue(controller.resultHBox.getStyleClass().contains("selected-challenge-result"));
		controller.onClicked(null);
		assertFalse(controller.resultHBox.getStyleClass().contains("selected-challenge-result"));
	}
}