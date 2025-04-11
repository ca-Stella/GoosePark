package project.app.profile;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import project.app.ChatController;
import project.app.TestController;
import project.data.authentication.ProfileAvatar;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class SelectAvatarControllerTest extends ApplicationTest {
	Stage stage;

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
			latch.countDown();  // Count down the latch when done
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			SelectAvatarController dialog = new SelectAvatarController(stage);
			dialog.showAndWait();
			latch.countDown();  // Count down the latch when done
		});

		assertFalse(latch.await(3, TimeUnit.SECONDS));
	}

	@Test
	void onSave() throws InterruptedException {
//		CountDownLatch latch = new CountDownLatch(1);
//
//		Platform.runLater(() -> {
//			SelectAvatarController dialog = new SelectAvatarController(stage);
//
//			Platform.runLater(dialog::onSave);
//			assertFalse(dialog.showAndWait().isPresent());
//			latch.countDown();  // Count down the latch when done
//		});
//
//		assertTrue(latch.await(3, TimeUnit.SECONDS));
	}

	@Test
	void onCancel() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			SelectAvatarController dialog = new SelectAvatarController(stage);

			Platform.runLater(dialog::onCancel);
			assertFalse(dialog.showAndWait().isPresent());
			latch.countDown();  // Count down the latch when done
		});

		assertTrue(latch.await(3, TimeUnit.SECONDS));
	}
}