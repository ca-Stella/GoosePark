package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeBoardTest {
    private TicTacToeBoard board;
    private PieceType pieceX;

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
        pieceX = PieceType.X;
    }

    @Test
    public void testTTTBoardInitialization() {
        assertEquals(9, board.getValidMinis().size(), "Initialization - not 9 valid minis");
    }

    @Test
    void testTTTBoardGetMini() {
        // Get specific mini
        board.getMini(Position.BOT).setIsFull();
        board.getMini(Position.TOP).placePiece(Position.MIDLEFT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.TOP).placePiece(Position.BOTLEFT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.TOP, pieceX);

        System.out.println(board);

        board.getMini(Position.TOP).placePiece(Position.TOPLEFT, pieceX);

        assertTrue(board.getMini(Position.BOT).getIsFull(), "mini we get for TOP is not full");
        assertFalse(board.getMini(Position.TOP).getIsFull(), "mini we get for BOT is full");
        assertEquals(board.getMini(Position.TOP).getEmptyPositions(), new ArrayList<>(Arrays.asList(Position.TOPRIGHT, Position.MID, Position.BOT, Position.BOTRIGHT)), "incorrect empty positions with getMini");
    }



    @Test
    void testTicTacToeBoardIsValidMoveValid() {
        assertTrue(board.isValidMove(Position.TOP, Position.MIDLEFT));
    }

    @Test
    void testTicTacToeBoardIsValidMoveInvalid() {
        assertTrue(board.getMini(Position.TOPLEFT).placePiece(Position.MID, PieceType.X));
        assertFalse(board.isValidMove(Position.TOPLEFT, Position.MID));
    }

    @Test
    void testTTTBoardSetValidMinis() {
        ArrayList<Position> valids = new ArrayList<>();
        valids.add(Position.TOP);
        valids.add(Position.MIDLEFT);
        board.setValidMinis(valids);

        assertEquals(valids, board.getValidMinis(), "Valid minis set");
    }


    @Test
    void testTTTBoardGetValidMinisInitial() {
        ArrayList<Position> allValid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT, Position.TOP, Position.TOPRIGHT, Position.MIDLEFT, Position.MID, Position.MIDRIGHT, Position.BOTLEFT, Position.BOT, Position.BOTRIGHT));
        assertEquals(allValid, board.getValidMinis(), "Not all minis are included in validMini at start");
    }

    @Test
    void testTTTBoardGetValidMinisAfterFillingSome() {
        ArrayList<Position> someValid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT, Position.TOP, Position.TOPRIGHT, Position.MIDLEFT, Position.MID, Position.BOT, Position.BOTRIGHT));
        board.getMini(Position.MIDRIGHT).setIsFull();
        board.getMini(Position.BOTLEFT).setIsFull();

        assertEquals(someValid, board.GetAllEmptyMini(), "midright and botleft not excluded");
    }

    @Test
    void testTTTBoardGetValidMinisAfterATurn() {
        ArrayList<Position> onevalid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT));
        board.setValidMinis(onevalid);
        assertEquals(onevalid, board.getValidMinis(), "getValidMinis after a turn is inaccurate");

    }

    @Test
    void testTTTBoardSwapSame() {
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        board.swapMinis(Position.MID, Position.MID);
        assertEquals(board.getMini(Position.MID), board.getMiniByPos(Position.MID));
    }

    @Test
    void testTTTBoardSwapDifferent() {
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.O);
        board.getMini(Position.MIDRIGHT).placePiece(Position.TOPLEFT, PieceType.X);
        board.swapMinis(Position.MID, Position.MIDRIGHT);
        assertEquals(board.getMini(Position.MIDRIGHT), board.getMiniByPos(Position.MID));
        assertEquals(board.getMini(Position.MID), board.getMiniByPos(Position.MIDRIGHT));
    }

    @Test
    void testTTTBoardCheckWin(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        assertEquals(board.getMini(Position.TOPLEFT).getWinner(), PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.BOTRIGHT, PieceType.X);
        assertEquals(board.getMini(Position.MIDLEFT).getWinner(), PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTLEFT, PieceType.X);
        assertTrue(board.checkWin(PieceType.X));
    }

    @Test
    void testTTTBoardCheckWinFalse(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);

        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOP, PieceType.X);

        board.getMini(Position.MID).placePiece(Position.BOTLEFT, PieceType.O);
        board.getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.O);
        board.getMini(Position.MID).placePiece(Position.BOT, PieceType.O);

        board.getMini(Position.BOTLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOP, PieceType.X);

        board.getMini(Position.BOTRIGHT).placePiece(Position.BOTLEFT, PieceType.X);
        board.getMini(Position.BOTRIGHT).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.BOTRIGHT).placePiece(Position.BOT, PieceType.X);

        assertFalse(board.checkWin(PieceType.X) || board.checkWin(PieceType.O));
    }

    @Test
    void tesTTTBoardCheckWinNull2(){
        assertFalse(board.checkWin(PieceType.X) || board.checkWin(PieceType.O));
    }

    @Test
    void testTTTBoardgetMiniByPosNull(){
        assertNull(board.getMiniByPos(null));
    }

    @Test
    void testTTTBoardCheckWinDiagonal1(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.BOTRIGHT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOTRIGHT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.BOTRIGHT).placePiece(Position.BOTLEFT, PieceType.X);
        assertTrue(board.checkWin(PieceType.X));
    }

    @Test
    void testTTTBoardCheckWinDiagonal2(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.TOPRIGHT).placePiece(Position.MID, PieceType.O);
        board.getMini(Position.TOPRIGHT).placePiece(Position.BOTLEFT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTRIGHT, PieceType.X);
        assertFalse(board.checkWin(PieceType.X) || board.checkWin(PieceType.O));
    }

    @Test
    void testTTTBoardCheckWinDiagonal4(){
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTLEFT, PieceType.X);
        assertTrue(board.checkWin(PieceType.X));
    }

    @Test
    void testTTTBoardCheckWin1(){
        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.BOTRIGHT, PieceType.X);
        assertTrue(board.checkWin(PieceType.X));
    }

    @Test
    void testTTTBoardCheckWin2(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.BOT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.BOT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.MIDLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.BOTRIGHT, PieceType.X);

        assertFalse(board.checkWin(PieceType.X) || board.checkWin(PieceType.O));
    }

    @Test
    void testTTTBoardCheckWin3(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.TOP).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.BOTRIGHT, PieceType.X);

        assertFalse(board.checkWin(PieceType.X));
    }

    @Test
    void testTTTBoardIsFullTrue(){
        board.getMini(Position.TOPLEFT).setIsFull();
        board.getMini(Position.TOP).setIsFull();
        board.getMini(Position.TOPRIGHT).setIsFull();
        board.getMini(Position.MIDLEFT).setIsFull();
        board.getMini(Position.MID).setIsFull();
        board.getMini(Position.MIDRIGHT).setIsFull();
        board.getMini(Position.BOTLEFT).setIsFull();
        board.getMini(Position.BOT).setIsFull();
        board.getMini(Position.BOTRIGHT).setIsFull();

        assertTrue(board.isFull());
    }

    @Test
    void testTTTBoardIsFullFalse(){
        board.getMini(Position.MID).setIsFull();

        assertFalse(board.isFull());
    }
}