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
    void testTTTMiniBoardInitialization() {
        TicTacToeMiniBoard miniboard = new TicTacToeMiniBoard();
        assertFalse(miniboard.getIsFull());
        assertEquals(WinState.NONE, miniboard.getEndState());
    }

    @Test
    void testTTTMiniBoardIsValidMoveValid() {
//      ...
//        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void testTTTMiniBoardIsValidMoveValidAfterFillingSome() {
//        assertTrue(miniboard.isValidMove(Position.TOP));
//        miniboard.placePiece(Position.TOP, PieceType.X);
//        assertTrue(miniboard.isValidMove(Position.MID));
    }

    @Test
    void testTTTMiniBoardIsValidMoveInvalidAfterFilling() {
//        assertTrue(miniboard.isValidMove(Position.TOP));
//        miniboard.placePiece(Position.TOP, PieceType.X);
//        assertTrue(miniboard.isValidMove(Position.MID));
    }


    @Test
    void testTTTMiniBoardGetEmptyPositionsAllEmpty() {

    }
    @Test
    void testTTTMiniBoardGetEmptyPositionsSomeEmpty() {

    }
    @Test
    void testTTTMiniBoardGetEmptyPositionsNoneEmpty() {

    }



    @Test
    void testTTTMiniBoardGetEndStateWon() {

    }
    @Test
    void testTTTMiniBoardGetEndStateLoss() {

    }
    @Test
    void testTTTMiniBoardGetEndStateTie() {

    }    @Test
    void testTTTMiniBoardGetEndStateOngoing() {

    }
    @Test
    void testTTTMiniBoardGetWinnerNone() {

    }
    @Test
    void testTTTMiniBoardGetWinnerOne() {

    }

    @Test
    void testTTTMiniBoardSetIsFullOnEmpty() {

    }

    @Test
    void testTTTMiniBoardSetIsFullOnPartial() {

    }
    @Test
    void testTTTMiniBoardSetIsFullOnFull() {

    }

    @Test
    void testTTTMiniBoardGetIsFullOnEmpty() {

    }

    @Test
    void testTTTMiniBoardGetIsFullOnPartial() {

    }
    @Test
    void testTTTMiniBoardGetIsFullOnFull() {

    }


    @Test
    void testTTTMiniBoardAllEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void testTTTMiniBoardSomeEmptyIndices() {
        // getEmptyIndices
    }



    @Test
    void testTTTMiniBoardNoEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void testTTTMiniBoardPlacePieceValid() {
    }

    @Test
    void testTTTMiniBoardPlacePieceInvalidOnTakenSpace() {
    }
}