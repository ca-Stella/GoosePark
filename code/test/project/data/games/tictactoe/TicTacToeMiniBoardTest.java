package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.WinState;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMiniBoardTest {
    private TicTacToeBoard board;

    private TicTacToeMiniBoard miniboard; // ETC.

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
        miniboard = board.getMini(Position.TOPLEFT); // etc.
    }

    @Test
    void TestTTTMiniBoardInitialization() {
        miniboard = new TicTacToeMiniBoard();
        assertFalse(miniboard.isFull());
        assertEquals(WinState.NONE, miniboard.getState());
    }

    @Test
    void TestTTTMiniBoardValidMove() {
        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void TestTTTMiniBoardValidMoveAfterFilling() {
        assertTrue(miniboard.isValidMove(Position.TOP));
        miniboard.placePiece(Position.TOP, PieceType.X);
        assertTrue(miniboard.isValidMove(Position.MID));
    }


    @Test
    void TestTTTMiniBoardInvalidMove() {
        miniboard.placePiece(Position.TOP, PieceType.X);
        assertTrue(miniboard.isValidMove(Position.TOP));
    }

    @Test
    void TestTTTMiniBoardValidTurn() {

    }

    @Test
    void TestTTTMiniBoardAllEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void TestTTTMiniBoardSomeEmptyIndices() {
        // getEmptyIndices
    }



    @Test
    void TestTTTMiniBoardNoEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void TestTTTMiniBoardNoWinner() {
        // getWinner
        // getState
    }




    @Test
    void TestTTTMiniBoardYesWinner() {
        // getWinner
        // getState
    }


    @Test
    void TestTTTMiniBoardTieWinner() {
            // getWinner
            // getState
    }



    @Test
    void TestTTTMiniBoardFull() {
    }

    @Test
    void TestTTTMiniBoardNotFull() {
    }

    @Test
    void TestTTTMiniBoardPlacePieceValid() {
    }

    @Test
    void TestTTTMiniBoardPlacePieceInvalid() {
    }
}