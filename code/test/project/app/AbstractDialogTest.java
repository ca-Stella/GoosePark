package project.app;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class AbstractDialogTest {
	AbstractController controller;
	Stage stage;

	static class TestDialog extends AbstractDialog<Integer> {
		public TestDialog(Stage stage, String fxmlPath) {
			super(stage, fxmlPath);
		}
	}

	@BeforeAll
	static void createFiles() throws IOException, InterruptedException {
		Platform.startup(() -> {});
		TestController.createFXML("test.fxml");
	}

	@AfterAll
	static void cleanupFiles() throws IOException {
		TestController.deleteFXML("test.fxml");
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
	void showAndWait() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			new TestDialog(stage, "test.fxml").showAndWait();
			latch.countDown();  // Count down the latch when done
		});

		assertFalse(latch.await(3, TimeUnit.SECONDS));
	}

	@Test
	void close() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		AtomicReference<TestDialog> dialog = new AtomicReference<>();
		AtomicReference<Optional<Integer>> result = new AtomicReference<>();

		Platform.runLater(() -> {
			dialog.set(new TestDialog(stage, "test.fxml"));

			Platform.runLater(() -> dialog.get().close());

			// This blocks until close is called
			result.set(dialog.get().showAndWait());
			latch.countDown();  // Count down the latch when done
		});

		latch.await();

		assertFalse(result.get().isPresent());
	}

	@Test
	void closeAndReturn() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		AtomicReference<TestDialog> dialog = new AtomicReference<>();
		AtomicReference<Optional<Integer>> result = new AtomicReference<>();

		Platform.runLater(() -> {
			dialog.set(new TestDialog(stage, "test.fxml"));

			Platform.runLater(() -> dialog.get().closeAndReturn(1));

			// This blocks until close is called
			result.set(dialog.get().showAndWait());
			latch.countDown();  // Count down the latch when done
		});

		latch.await();

		assertTrue(result.get().isPresent());
		assertEquals(1, result.get().get());
	}
}