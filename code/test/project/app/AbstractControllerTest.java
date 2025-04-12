package project.app;

import javafx.application.Platform;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.games.AbstractGameController;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class AbstractControllerTest extends ApplicationTest {
	AbstractController controller;
	Stage stage;

	@BeforeAll
	static void createFiles() throws IOException {
		TestController.createFXML("test.fxml");
		TestController.createFXML("games/far-test.fxml");
		TestController.createFXML("broken-test.fxml", "SOME BAD STUFF");
	}

	@AfterAll
	static void cleanupFiles() throws IOException {
		TestController.deleteFXML("test.fxml");
		TestController.deleteFXML("games/far-test.fxml");
		TestController.deleteFXML("broken-test.fxml");
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new TestController(stage, "test.fxml");
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		latch.await();
	}

	@Test
	void start() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			assertFalse(stage.isShowing());
			controller = new TestController(stage, "test.fxml");
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));

		AbstractController actualController;
		assertNotNull(stage.getScene());
		actualController = (AbstractController) stage.getScene().getUserData();
		assertInstanceOf(TestController.class, actualController);
		assertEquals(controller, actualController);
		assertTrue(stage.isShowing());

	}

	@Test
	void load() throws InterruptedException {
		assertInstanceOf(AnchorPane.class, controller.load());

		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			assertNull(new TestController(stage, "broken-test.fxml").load());
			latch.countDown();  // Count down the latch when done
		});

		assertFalse(latch.await(5, TimeUnit.SECONDS));
	}

	@Test
	void switchWindow() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		actualController.set((AbstractController) stage.getScene().getUserData());

		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			controller.switchWindow(new TestController(stage, "test.fxml"));
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertInstanceOf(TestController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void createErrAlert() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			assertDoesNotThrow(() -> controller.createErrAlert(
				new RuntimeException("Error for Testing"),
				"This is a test."));
			latch.countDown();  // Count down the latch when done
		});
		assertFalse(latch.await(1, TimeUnit.SECONDS));
	}

	@Test
	void getResource() {
		assertEquals(getClass().getResource("test.fxml"), controller.getResource());

		CountDownLatch latch = new CountDownLatch(1);

		AtomicReference<AbstractController> complexController = new AtomicReference<>();
		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			complexController.set(new TestController(stage, "far-test.fxml", AbstractGameController.class));
			assertEquals(AbstractGameController.class.getResource("far-test.fxml"),
				complexController.get().getResource());
			assertThrows(AssertionError.class, () -> new TestController(stage, "bad-file.fxml"));
			latch.countDown();  // Count down the latch when done
		});
	}

	@Test
	void getStage() {
		assertEquals(stage, controller.getStage());
	}
}