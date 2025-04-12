package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.WinState;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMiniBoardTest {
    private TicTacToeBoard board;

    private TicTacToeMiniBoard topMini; // ETC.
    private TicTacToeMiniBoard botLeftMini; // ETC.
    private TicTacToeMiniBoard midMini;

    @BeforeEach
    void BeforeEach() {
//        board = new TicTacToeBoard();
//        topMini = board.getMini(Position.TOP); // etc.
//        botLeftMini = board.getMini(Position.BOTLEFT); // etc.
//        midMini = board.getMini(Position.MID);

        topMini = new TicTacToeMiniBoard();
        botLeftMini = new TicTacToeMiniBoard();
        midMini = new TicTacToeMiniBoard();
    }


    @Test
    void testTTTMiniBoardInitialization() {
        TicTacToeMiniBoard miniboard = new TicTacToeMiniBoard();
        assertFalse(miniboard.getIsFull(), "Board is somehow full.");
        assertEquals(WinState.NONE, miniboard.getEndState(), "Board winstate is not None.");
    }

    @Test
    void testTTTMiniBoardIsValidMoveValid() {
        assertTrue(topMini.isValidMove(Position.MID), "Middle position not valid.");
    }

    @Test
    void testTTTMiniBoardIsValidMoveValidAfterFillingSome() {
        assertTrue(topMini.isValidMove(Position.MID), "Mid position is not initially valid.");
        topMini.placePiece(Position.TOP, PieceType.X);
        assertTrue(topMini.isValidMove(Position.MID), "Mid position is not valid when Top position has been taken.");
    }

    @Test
    void testTTTMiniBoardIsValidMoveInvalidAfterFilling() {
        assertTrue(topMini.isValidMove(Position.TOP), "Top position is not initially valid.");
        topMini.placePiece(Position.TOP, PieceType.X);
        assertFalse(topMini.isValidMove(Position.TOP), "Top position is valid despite being taken.");
    }


    @Test
    void testTTTMiniBoardGetEmptyPositionsAllEmpty() {
        ArrayList<Position> expected = new ArrayList<>(9);
        for (int i = 0; i < 9; i++){
            expected.add(Position.indToPos(i));
        }
        assertEquals(expected, topMini.getEmptyPositions(), "Empty positions ArrayList not full.");
    }

    @Test
    void testTTTMiniBoardGetEmptyPositionsSomeEmpty() {
        ArrayList<Position> expected = new ArrayList<>(9);

        int[] excluded = {0, 3};

        for (int i = 0; i < 9; i++){
            if (!Arrays.asList(excluded).contains(i)){
                expected.add(Position.indToPos(i));
            } else {
                topMini.placePiece(Position.indToPos(i), PieceType.X);
            }
        }

        assertEquals(expected, topMini.getEmptyPositions(), "Empty positions likely contained filled positions.");
    }

    @Test
    void testTTTMiniBoardGetEmptyPositionsNoneEmpty() {
        ArrayList<Position> expected = new ArrayList<>(9);

        for (int i = 0; i < 9; i++){
            topMini.placePiece(Position.indToPos(i), PieceType.X);
        }

        assertEquals(expected, topMini.getEmptyPositions(), "getEmptyPositions contain filled positions.");
        assertEquals(0, topMini.getEmptyPositions().size(), "Size of empty positions not 0.");
    }

    @Test
    void testTTTMiniBoardGetEndStateWon() {
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate is not initially None.");
        topMini.placePiece(Position.TOPRIGHT, PieceType.X);
        topMini.placePiece(Position.MID, PieceType.X);
        topMini.placePiece(Position.BOTLEFT, PieceType.X);
        assertEquals(PieceType.X, topMini.getWinner(), "Winner is not X after 3 in a row.");
        assertEquals(WinState.WIN, topMini.getEndState(), "Winstate is not WON after a 3 in a row. (X)");

        assertEquals(WinState.NONE, midMini.getEndState());
        midMini.placePiece(Position.TOPLEFT, PieceType.O);
        midMini.placePiece(Position.BOTRIGHT, PieceType.O);
        midMini.placePiece(Position.MID, PieceType.X);
        assertEquals(WinState.NONE, midMini.getEndState(), "Winstate is not None after some non-winning plays.");
    }

    @Test
    void testTTTMiniBoardGetEndStateLoss() {
        // Not sure to test this oops
    }

    @Test
    void testTTTMiniBoardGetEndStateTie() {
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not initially None.");

        // Fills Board like:
        // X _ X
        // X _ X
        // _ X _
        topMini.placePiece(Position.TOPLEFT, PieceType.X);
        topMini.placePiece(Position.TOPRIGHT, PieceType.X);
        topMini.placePiece(Position.MIDLEFT, PieceType.X);
        topMini.placePiece(Position.MIDRIGHT, PieceType.X);
        topMini.placePiece(Position.BOT, PieceType.X);

        // Fills Board like:
        // _ O _
        // _ O _
        // O _ O

        topMini.placePiece(Position.TOP, PieceType.O);
        topMini.placePiece(Position.MID, PieceType.O);
        topMini.placePiece(Position.BOTLEFT, PieceType.O);
        topMini.placePiece(Position.BOTRIGHT, PieceType.O);

        assertEquals(WinState.TIE, topMini.getEndState(), "Board is full with no winner, but winstate is not Tie.");
    }

    @Test
    void testTTTMiniBoardGetEndStateOngoing() {
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not initially None.");

        // Fills Board like:
        // X _ X
        // X _ X
        // _ X _
        topMini.placePiece(Position.TOPLEFT, PieceType.X);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (1).");

        topMini.placePiece(Position.TOPRIGHT, PieceType.X);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (2).");

        topMini.placePiece(Position.MIDLEFT, PieceType.X);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (3).");

        topMini.placePiece(Position.MIDRIGHT, PieceType.X);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (4).");

        topMini.placePiece(Position.BOT, PieceType.X);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (5).");

        // Fills Board like:
        // _ O _
        // _ O _
        // O _ O

        topMini.placePiece(Position.TOP, PieceType.O);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (6).");

        topMini.placePiece(Position.MID, PieceType.O);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (7).");

        topMini.placePiece(Position.BOTLEFT, PieceType.O);
        assertEquals(WinState.NONE, topMini.getEndState(), "Winstate not None after placing pieces (8).");
    }

    @Test
    void testTTTMiniBoardGetWinnerNone() {
        assertNull(topMini.getWinner(), "Winner not initially None.");
        for (int i = 0; i < 5; i++){
            if (i%2 == 0){
                topMini.placePiece(Position.indToPos(i), PieceType.X);
            }
            else {
                topMini.placePiece(Position.indToPos(i), PieceType.O);
            }
            assertNull(topMini.getWinner(), "Winnner is not None after placing pieces.");
        }
    }

    @Test
    void testTTTMiniBoardGetWinnerOne() {
        assertEquals(WinState.NONE, topMini.getEndState(), "WinState is not initially None.");
        topMini.placePiece(Position.TOPLEFT, PieceType.X);
        topMini.placePiece(Position.MIDLEFT, PieceType.X);
        topMini.placePiece(Position.BOTLEFT, PieceType.X);
        assertEquals(WinState.WIN, topMini.getEndState(), "WinState is not WON after a 3 in a row (X).");
        assertEquals(PieceType.X, topMini.getWinner(), "Winner is not X after a 3 in a row.");

        assertEquals(WinState.NONE, midMini.getEndState(), "WinState is not initially None.");
        midMini.placePiece(Position.TOPLEFT, PieceType.O);
        midMini.placePiece(Position.MID, PieceType.O);
        midMini.placePiece(Position.BOTRIGHT, PieceType.O);
        assertEquals(WinState.WIN, midMini.getEndState(), "WinState is not WON after a 3 in a row (O).");
        assertEquals(PieceType.O, midMini.getWinner(), "Winner is not O after a 3 in a row.");
    }

    @Test
    void testTTTMiniBoardSetIsFullOnEmpty() {
        assertFalse(midMini.getIsFull(), "isFull is true initially.");
        midMini.setIsFull();
        assertTrue(midMini.getIsFull(), "isFull not true after setting isFull.");
    }

    @Test
    void testTTTMiniBoardSetIsFullOnFull() {
        assertFalse(midMini.getIsFull(), "isFull is true initially.");
        for (int i = 0; i < 9; i++){
            topMini.placePiece(Position.indToPos(i), PieceType.X);
        }
    }

    @Test
    void testTTTMiniBoardGetIsFullOnEmpty() {
        assertFalse(midMini.getIsFull(), "isFull is true initially.");

        midMini.setIsFull();
        assertTrue(midMini.getIsFull(), "isFull after setting isFull.");
    }

    @Test
    void testTTTMiniBoardGetIsFullOnPartial() {
        assertFalse(topMini.getIsFull(), "isFull is true initially.");
        for (int i = 0; i < 5; i++){
            if (i%2 == 0){
                topMini.placePiece(Position.indToPos(i), PieceType.X);
            }
            else {
                topMini.placePiece(Position.indToPos(i), PieceType.O);
            }
            assertFalse(topMini.getIsFull(), "isFull is set true when adding positions, but board is not full.");
        }
    }

    @Test
    void testTTTMiniBoardGetIsFullOnFull() {
        assertFalse(topMini.getIsFull(), "isFull is true initially.");
        for (int i = 0; i < 9; i++) {
            if (i % 2 == 0) {
                topMini.placePiece(Position.indToPos(i), PieceType.X);
            } else {
                topMini.placePiece(Position.indToPos(i), PieceType.O);
            }
        }
        assertTrue(topMini.getIsFull(), "isFull is false despite board being filled.");
    }

    @Test
    void testTTTMiniBoardPlacePieceValid() {
        assertTrue(topMini.placePiece(Position.TOPLEFT, PieceType.X), "Did not place X.");
        assertTrue(topMini.placePiece(Position.TOP, PieceType.O), "Did not place O.");
    }

    @Test
    void testTTTMiniBoardPlacePieceInvalidOnTakenSpace() {
        topMini.placePiece(Position.TOP, PieceType.X);
        assertFalse(topMini.placePiece(Position.TOP, PieceType.O), "Placed O on existing piece.");
        assertFalse(topMini.placePiece(Position.TOP, PieceType.X), "Placed X on existing piece.");
    }

    @Test
    void testTTTSimulatePiecesWin(){
        topMini.placePiece(Position.TOPLEFT, PieceType.X);
        topMini.placePiece(Position.MID, PieceType.X);
        assertTrue(topMini.simulatePlacePiece(Position.BOTRIGHT, PieceType.X));
    }

    @Test
    void testTTTSimulatePiecesNotWin(){
        topMini.placePiece(Position.TOPLEFT, PieceType.X);
        topMini.placePiece(Position.MID, PieceType.X);
        assertFalse(topMini.simulatePlacePiece(Position.BOTRIGHT, PieceType.O));
    }

    @Test
    void testTTTtoString(){
        topMini.placePiece(Position.MID, PieceType.X);
        String board = """
                ___
                _X_
                ___
                """;
        assertEquals(board, topMini.toString());
    }

    @Test
    void testSetEndGameState1(){
        topMini.setEndState(WinState.NONE);
        assertEquals(topMini.getEndState(), WinState.NONE);
    }

}