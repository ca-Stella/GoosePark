package project.app.authentication;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class CaptchaDialogTest extends ApplicationTest {
	Stage stage;

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void initialize() throws InterruptedException {
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			CaptchaDialog dialog = new CaptchaDialog(stage);
			result.set(dialog.showAndWait());
			latch.countDown();
		});

		// an empty password fails to meet criteria so the dialog stays open
		assertFalse(latch.await(5, TimeUnit.SECONDS));
		assertNull(result.get());
	}
}