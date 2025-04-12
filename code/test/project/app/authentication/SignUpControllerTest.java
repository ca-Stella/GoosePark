package project.app.authentication;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.MainMenuController;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

class SignUpControllerTest extends ApplicationTest {
	SignUpController controller;
	Stage stage;

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			controller = new SignUpController(stage);
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await();
	}

	@Test
	void connect() {
		assertNotNull(controller.load());
	}

	@Test
	void getPasswordField1() {
	}

	@Test
	void onSignUp() {
	}

	@Test
	void onBack() {
	}
}