package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeBoardTest {
    private TicTacToeBoard board;

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
    }

    @Test
    public void testTTTBoardInitialization() {
        assertEquals(3, board.getSize());
    }

    @Test
    void testTTTBoardPlayTurnValid() {
    }

    @Test
    void testTTTBoardPlayTurnInvalid() {
    }
    @Test
    void testTicTacToeBoardSuccessfulSwap() {
    }
    @Test
    void testTTTBoardGetRandomMini() {
    }
    @Test
    void testTTTBoardSetValidMinis() {
    }

    @Test
    void testTTTBoardGetValidMinis() {
    }
    @Test
    void testTTTBoardGetMini() {
        // Get specific mini
    }

    @Test
    void testTTTBoardGetMiniOutOfBounds() {
    }

}
