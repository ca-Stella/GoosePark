package project.app.games;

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
import project.app.authentication.LogInController;
import project.app.matchmaking.ChallengeController;
import project.app.matchmaking.InQueueController;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class GameSelectMenuControllerTest extends ApplicationTest {
	GameSelectMenuController controller;
	Stage stage;

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new GameSelectMenuController(stage);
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
			node.set(new GameSelectMenuController(stage).load());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertNotNull(node);
	}

	@Test
	void onLogOut() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameSelectMenuController.class, actualController.get());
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
	void onBack() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameSelectMenuController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onBack();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(MainMenuController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void onChallengePlayer() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameSelectMenuController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch1 = new CountDownLatch(1);

		Platform.runLater(() -> {
			// join queue with no game selected
			controller.onChallengePlayer();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch1.countDown();
		});

		assertTrue(latch1.await(5, TimeUnit.SECONDS));
		assertEquals(controller, actualController.get());

		CountDownLatch latch2 = new CountDownLatch(1);

		Platform.runLater(() -> {
			// join queue after selecting game
			controller.onSelectConnect4();
			controller.onChallengePlayer();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch2.countDown();
		});

		assertTrue(latch2.await(5, TimeUnit.SECONDS));
		assertInstanceOf(ChallengeController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void onJoinQueue() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameSelectMenuController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch1 = new CountDownLatch(1);

		Platform.runLater(() -> {
			// join queue with no game selected
			controller.onJoinQueue();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch1.countDown();
		});

		assertTrue(latch1.await(5, TimeUnit.SECONDS));
		assertEquals(controller, actualController.get());

		CountDownLatch latch2 = new CountDownLatch(1);

		Platform.runLater(() -> {
			// join queue after selecting game
			controller.onSelectConnect4();
			controller.onJoinQueue();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch2.countDown();
		});

		assertTrue(latch2.await(5, TimeUnit.SECONDS));
		assertInstanceOf(InQueueController.class, actualController.get());
		assertNotEquals(controller, actualController.get());

	}

	@Test
	void onSelectTicTacToe() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onSelectTicTacToe();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onSelectConnect4() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onSelectConnect4();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void onSelectChess() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onSelectChess();
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
	}
}