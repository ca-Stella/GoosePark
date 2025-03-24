package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMiniBoardTest {
    private TicTacToeBoard board;

    private TicTacToeMiniBoard miniboard; // ETC.

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
        miniboard = new TicTacToeMiniBoard(board); // etc.
    }

    @Test
    void TestTTTMiniBoardInitialization() {
        assertEquals(TicTacToeBoard.class, miniboard.getParent().getClass());
    }


    @Test
    void TestTTTMiniBoardValidMove() {
        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void TestTTTMiniBoardValidMoveAfterFilling() {
        assertTrue(miniboard.isValidMove(Position.TOP));
        miniboard.placePiece(Position.TOP);
        assertTrue(miniboard.isValidMove(Position.MID));
    }



    @Test
    void TestTTTMiniBoardInvalidMove() {
        miniboard.placePiece(Position.TOP);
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