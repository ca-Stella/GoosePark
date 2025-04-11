package project.data.games.connect_four;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import org.junit.jupiter.api.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.image.ImageView;


import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This test class focuses on verifying animation-related behavior in the Connect 4 game board.
 *
 * These tests ensure that:
 * - Chip drop animations behave correctly for both player and opponent moves.
 * - Special chip effects (like bombs) trigger visual and logical changes as expected.
 * - Gravity changes apply correct board rotation and callback handling.
 * - Visibility and rendering updates for UI tiles are properly handled post-animation.
 *
 * Note: These tests rely on JavaFX components and animations, and use Platform.runLater()
 * along with synchronization (e.g., CountDownLatch) to handle asynchronous operations reliably.
 *
 * Made with the assistance of ChatGPT to help test javaFX
 */


public class C4ControllerTest {

    private Connect4Board board;


    @BeforeEach
    public void setUp() {
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException e) {}

        this.board = new Connect4Board();
        board.setGridPane(new GridPane());
        board.setBoardImgView(new ImageView());
        GridPane gridPane = new GridPane();

        AnchorPane dummyParent = new AnchorPane();
        dummyParent.getChildren().add(gridPane);

        board.setGridPane(gridPane);
        board.setBoardImgView(new ImageView());
        board.setTesting(false);  // animations enabled
    }

    @Test
    void dropChipAnimation_CallsCallbackAndPlacesChip_Player() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            board.dropChipAnimation(
                    -1, -1, 6, 3, ChipType.GREEN,
                    true, false, false,
                    latch::countDown // callback signals the latch
            );
        });

        boolean completed = latch.await(2, TimeUnit.SECONDS); // wait max 2s

        assertTrue(completed, "Animation callback was not called in time");
        assertEquals(ChipType.GREEN, board.getTile(6, 3).getChip());
    }

    @Test
    void dropChipAnimation_PlacesOpponentRedChip() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            board.dropChipAnimation(-1, -1, 6, 2, ChipType.RED, false, false, false, latch::countDown);
        });

        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertEquals(ChipType.RED, board.getTile(6, 2).getChip());
    }

    @Test
    void dropChipAnimation_BombClearsNearbyChips() throws InterruptedException {
        board.setTile(6, 3, ChipType.GREEN, true);  // will be removed by bomb

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            board.dropChipAnimation(-1, -1, 5, 3, ChipType.BOMB, true, false, false, latch::countDown);
        });

        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertEquals(ChipType.BOMB, board.getTile(6, 3).getChip()); // bomb effect
    }

    @Test
    void dropChipAnimation_FromTop_AnimatesCorrectly() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            board.dropChipAnimation(3, ChipType.GREEN, true, false, latch::countDown);
        });

        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertEquals(ChipType.GREEN, board.getTile(6, 3).getChip());
    }

    @Test
    void dropChipAnimation_ToLocation_PlacesChip() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            board.dropChipAnimation(5, 2, ChipType.RED, false, latch::countDown);
        });

        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertEquals(ChipType.RED, board.getTile(5, 2).getChip());
    }


    @Test
    void enableVisibilityTile_MakesChipVisible() {
        board.setTile(4, 1, ChipType.GREEN, true);
        board.getTile(4, 1).getStackPane().getChildren().get(1).setVisible(false);

        Platform.runLater(() -> {
            board.enableVisibilityTile(4, 1);
        });

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {}

        assertTrue(board.getTile(4, 1).getStackPane().getChildren().get(1).isVisible());
    }

    @Test
    void applyGravityRotation_LeftDirection_RotatesAndRunsCallback() throws InterruptedException {
        board.setTile(6, 0, ChipType.GREEN, true);
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            board.applyGravityRotation(Direction.LEFT, latch::countDown);
        });

        assertTrue(latch.await(2, TimeUnit.SECONDS));
        // Tile should now be bottom-right
        assertEquals(ChipType.GREEN, board.getTile(6, 6).getChip());
    }

}
