package project.app.matchmaking;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class AcceptChallengeDialogTest {
	Stage stage;

	static User user1;

	@BeforeAll
	static void logInUsers() {
		Platform.startup(() -> {
			user1 = Database.readUserFromDBWithEmail("player1@example.com");
			if (user1 == null) {
				user1 = RegisterUser.registerAccount("player1", "player1@example.com", "password!123");
			}
			assertNotNull(user1);
			LogInUser.login("player1@example.com", "password!123");
		});
	}

	@AfterAll
	static void logOutUsers() {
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
		AtomicReference<Object> chess = new AtomicReference<>();
		AtomicReference<Object> connect4 = new AtomicReference<>();
		AtomicReference<Object> tictactoe = new AtomicReference<>();

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			chess.set(new AcceptChallengeDialog(stage, null, MatchManager.GameType.CHESS).load());
			connect4.set(new AcceptChallengeDialog(stage, null, MatchManager.GameType.CONNECT4).load());
			tictactoe.set(new AcceptChallengeDialog(stage, null, MatchManager.GameType.TIC_TAC_TOE).load());

			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertNotNull(chess.get());
		assertNotNull(connect4.get());
		assertNotNull(tictactoe.get());
	}

	@Test
	void onAccept() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();
		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			AcceptChallengeDialog dialog = new AcceptChallengeDialog(stage, null, MatchManager.GameType.CHESS);

			Platform.runLater(dialog::onAccept);

			result.set(dialog.showAndWait());
			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		result.get().ifPresentOrElse(Assertions::assertTrue, Assertions::fail);
	}

	@Test
	void onDeny() throws InterruptedException {
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);
		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			AcceptChallengeDialog dialog = new AcceptChallengeDialog(stage, null, MatchManager.GameType.CHESS);

			Platform.runLater(dialog::onDeny);

			result.set(dialog.showAndWait());
			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		result.get().ifPresentOrElse(Assertions::assertFalse, Assertions::fail);
	}

	@Test
	void getOpponentID() throws InterruptedException {
		AtomicReference<AcceptChallengeDialog> dialog = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			dialog.set(new AcceptChallengeDialog(stage, user1.getUserID(), MatchManager.GameType.CHESS));
			latch.countDown();  // Count down the latch when done

		});
		latch.await();

		assertEquals(user1.getUserID(), dialog.get().getOpponentID());
	}
}