package project.app.authentication;

import com.almasb.fxgl.physics.box2d.collision.AABB;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.app.TestController;

import java.io.IOException;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ResetPasswordDialogTest extends ApplicationTest {
	Stage stage;

	@BeforeAll
	static void createFiles() throws IOException, InterruptedException {
	}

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
	void onSave() throws InterruptedException {
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			ResetPasswordDialog dialog = new ResetPasswordDialog(stage, "abc123@abc.ca");

			Platform.runLater(dialog::onSave);

			result.set(dialog.showAndWait());
			latch.countDown();
		});

		// an empty password fails to meet criteria so the dialog stays open
		assertFalse(latch.await(5, TimeUnit.SECONDS));
		assertNull(result.get());
	}

	@Test
	void onCancel() throws InterruptedException {
		AtomicReference<Optional<Boolean>> result = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			ResetPasswordDialog dialog = new ResetPasswordDialog(stage, "abc123@abc.ca");

			Platform.runLater(dialog::onCancel);

			result.set(dialog.showAndWait());
			latch.countDown();
		});

		// an empty password fails to meet criteria so the dialog stays open
		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertFalse(result.get().isPresent());
	}
}