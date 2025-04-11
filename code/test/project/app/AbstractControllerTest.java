package project.app;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import project.app.games.AbstractGameController;
import project.data.matchmaking.Match;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class AbstractControllerTest extends ApplicationTest {
	static String fileContents =
"""
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.*?>
<AnchorPane xmlns="http://javafx.com/javafx"/>
""";

	AbstractController controller;
	Stage stage;

	static class TestController extends AbstractController {
		public TestController(Stage stage, String fxmlPath) {
			super(stage, fxmlPath);
		}

		public TestController(Stage stage, String fxmlPath, Class<? extends AbstractController> controllerClass) {
			super(stage, fxmlPath, controllerClass);
		}

		@Override
		protected void connect() throws IOException {}
	}

	@BeforeAll
	static void createFiles() throws IOException {
		Files.write(Path.of("target/classes/project/app/test.fxml"), List.of(fileContents),
			StandardOpenOption.CREATE,
			StandardOpenOption.TRUNCATE_EXISTING);
		Files.write(Path.of("target/classes/project/app/games/far-test.fxml"), List.of(fileContents),
			StandardOpenOption.CREATE,
			StandardOpenOption.TRUNCATE_EXISTING);
		Files.write(Path.of("target/classes/project/app/broken-test.fxml"), List.of(fileContents+"SOME BAD STUFF"),
			StandardOpenOption.CREATE,
			StandardOpenOption.TRUNCATE_EXISTING);
	}

	@AfterAll
	static void cleanupFiles() throws IOException {
		Files.delete(Path.of("target/classes/project/app/test.fxml"));
		Files.delete(Path.of("target/classes/project/app/games/far-test.fxml"));
		Files.delete(Path.of("target/classes/project/app/broken-test.fxml"));
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		// Create a latch to wait for the Platform.runLater to finish
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			controller = new TestController(stage, "test.fxml");
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		latch.await();
	}

	@Test
	void start() {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			assertFalse(stage.isShowing());
			controller = new TestController(stage, "test.fxml");
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(TestController.class, actualController.get());
		assertEquals(controller, actualController.get());
		assertTrue(stage.isShowing());

	}

	@Test
	void load() {
		assertInstanceOf(AnchorPane.class, controller.load());

		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			assertNull(new TestController(stage, "broken-test.fxml").load());
			latch.countDown();  // Count down the latch when done
		});
	}

	@Test
	void switchWindow() {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		actualController.set((AbstractController) stage.getScene().getUserData());

		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			controller.switchWindow(new TestController(stage, "test.fxml"));

			actualController.set((AbstractController) stage.getScene().getUserData());
			assertInstanceOf(TestController.class, actualController.get());
			assertNotEquals(controller, actualController.get());
			latch.countDown();  // Count down the latch when done
		});
	}

	@Test
	void createErrAlert() {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			assertDoesNotThrow(() -> controller.createErrAlert(
				new RuntimeException("Testing Error"),
				"This is a test."));
			latch.countDown();  // Count down the latch when done
		});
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