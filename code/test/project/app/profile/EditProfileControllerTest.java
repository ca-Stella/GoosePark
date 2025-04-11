package project.app.profile;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.TestController;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;


class EditProfileControllerTest extends ApplicationTest {
	Stage stage;

	@BeforeAll
	static void createFiles() throws IOException, InterruptedException {
		TestController.createFXML("test.fxml");
	}

	@AfterAll
	static void cleanupFiles() throws IOException {
		WaitForAsyncUtils.waitForFxEvents();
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
	void connect() {
	}

	@Test
	void onSelectAvatar() {
	}

	@Test
	void onResetPassword() {
	}

	@Test
	void onSave() {
	}

	@Test
	void onReset() {
	}

	@Test
	void onCancel() {
	}
}