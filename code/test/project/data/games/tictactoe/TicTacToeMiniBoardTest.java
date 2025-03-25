package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.WinState;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMiniBoardTest {
    private TicTacToeBoard board;

    private TicTacToeMiniBoard topMini; // ETC.
    private TicTacToeMiniBoard botLeftMini; // ETC.

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
        topMini = board.getMini(Position.TOP); // etc.
        botLeftMini = board.getMini(Position.BOTLEFT); // etc.
    }

    @Test
    void TestTTTMiniBoardInitialization() {
        TicTacToeMiniBoard miniboard = new TicTacToeMiniBoard();
        assertFalse(miniboard.getIsFull());
        assertEquals(WinState.NONE, miniboard.getEndState());
    }

    @Test
    void TestTTTMiniBoardIsValidMoveValid() {
//      ...
//        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void TestTTTMiniBoardIsValidMoveValidAfterFillingSome() {
//        assertTrue(miniboard.isValidMove(Position.TOP));
//        miniboard.placePiece(Position.TOP, PieceType.X);
//        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void TestTTTMiniBoardIsValidMoveInvalidAfterFilling() {
//        assertTrue(miniboard.isValidMove(Position.TOP));
//        miniboard.placePiece(Position.TOP, PieceType.X);
//        assertTrue(miniboard.isValidMove(Position.MID));
    }


    @Test
    void TestTTTMiniBoardGetEmptyPositionsAllEmpty() {

    }
    @Test
    void TestTTTMiniBoardGetEmptyPositionsSomeEmpty() {

    }
    @Test
    void TestTTTMiniBoardGetEmptyPositionsNoneEmpty() {

    }



    @Test
    void TestTTTMiniBoardGetEndStateWon() {

    }
    @Test
    void TestTTTMiniBoardGetEndStateLoss() {

    }
    @Test
    void TestTTTMiniBoardGetEndStateTie() {

    }    @Test
    void TestTTTMiniBoardGetEndStateOngoing() {

    }
    @Test
    void TestTTTMiniBoardGetWinnerNone() {

    }
    @Test
    void TestTTTMiniBoardGetWinnerOne() {

    }

    @Test
    void TestTTTMiniBoardSetIsFullOnEmpty() {

    }

    @Test
    void TestTTTMiniBoardSetIsFullOnPartial() {

    }
    @Test
    void TestTTTMiniBoardSetIsFullOnFull() {

    }

    @Test
    void TestTTTMiniBoardGetIsFullOnEmpty() {

    }

    @Test
    void TestTTTMiniBoardGetIsFullOnPartial() {

    }
    @Test
    void TestTTTMiniBoardGetIsFullOnFull() {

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
    void TestTTTMiniBoardPlacePieceValid() {
    }

    @Test
    void TestTTTMiniBoardPlacePieceInvalidOnTakenSpace() {
    }
}