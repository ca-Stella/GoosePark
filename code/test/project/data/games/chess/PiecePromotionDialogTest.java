package project.data.games.chess;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import project.app.ChatController;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

class PiecePromotionDialogTest extends ApplicationTest {

	@Test
	void dialogTest() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			assertDoesNotThrow(() -> new PiecePromotionDialog(true));
			latch.countDown();  // Count down the latch when done
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await();
	}

}