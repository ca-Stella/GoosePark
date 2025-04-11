package project.app.authentication;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.TestController;
import project.data.authentication.EmailVerificationSession;

import java.io.IOException;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class EnterOTPDialogTest extends ApplicationTest {
	@BeforeAll
	static void startThread() {
		WaitForAsyncUtils.waitForFxEvents();
	}

	@Test
	void onVerifyCode() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();

		Platform.runLater(() -> {
			EnterOTPDialog dialog = new EnterOTPDialog(null, "email", new EmailVerificationSession());

			Platform.runLater(dialog::onVerifyCode);

			result.set(dialog.showAndWait());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertTrue(result.get().isPresent());
		assertFalse(result.get().get());
	}

	@Test
	void onCancel() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();

		Platform.runLater(() -> {
			EnterOTPDialog dialog = new EnterOTPDialog(null, "email", new EmailVerificationSession());

			Platform.runLater(dialog::onCancel);

			result.set(dialog.showAndWait());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertFalse(result.get().isPresent());
	}
}