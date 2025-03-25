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
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.BOTLEFT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.TOP, pieceX);
        board.getMini(Position.TOP).placePiece(Position.TOPLEFT, pieceX);

        assertTrue(board.getMini(Position.BOT).getIsFull(), "mini we get for TOP is not full");
        assertFalse(board.getMini(Position.TOP).getIsFull(), "mini we get for BOT is full");
        assertEquals(board.getMini(Position.TOP).getEmptyPositions(), new ArrayList<>(Arrays.asList(Position.TOPRIGHT, Position.MID, Position.BOT, Position.BOTRIGHT)), "incorrect empty positions with getMini");
    }

    @Test
    void testTTTBoardGetRandMini() {
        // Can we even get the boards?
        assertNotNull(board.getRandMini(Position.TOP), "TOP");
        assertNotNull(board.getRandMini(Position.TOPLEFT), "TOPLEFT");
        assertNotNull(board.getRandMini(Position.TOPRIGHT), "TOPRIGHT");
        assertNotNull(board.getRandMini(Position.MIDLEFT), "MIDLEFT");
        assertNotNull(board.getRandMini(Position.MID), "MID");
        assertNotNull(board.getRandMini(Position.MIDRIGHT), "MIDRIGHT");
        assertNotNull(board.getRandMini(Position.BOTLEFT), "BOTLEFT");
        assertNotNull(board.getRandMini(Position.BOT), "BOT");
        assertNotNull(board.getRandMini(Position.BOTRIGHT), "BOTRIGHT");

        // Did we get a different board than the one specified?
        assertNotEquals(board.getMini(Position.TOPLEFT), board.getRandMini(Position.TOPLEFT), "TOPLEFT received");
        assertNotEquals(board.getMini(Position.TOP), board.getRandMini(Position.TOP), "TOP received");
        assertNotEquals(board.getMini(Position.TOPRIGHT), board.getRandMini(Position.TOPRIGHT), "TOPRIGHT received");
        assertNotEquals(board.getMini(Position.MIDLEFT), board.getRandMini(Position.MIDLEFT), "MIDLEFT received");
        assertNotEquals(board.getMini(Position.MID), board.getRandMini(Position.MID), "MID received");
        assertNotEquals(board.getMini(Position.MIDRIGHT), board.getRandMini(Position.MIDRIGHT), "MIDRIGHT received");
        assertNotEquals(board.getMini(Position.BOTLEFT), board.getRandMini(Position.BOTLEFT), "BOTLEFT received");
        assertNotEquals(board.getMini(Position.BOT), board.getRandMini(Position.BOT), "BOT received");
        assertNotEquals(board.getMini(Position.BOTRIGHT), board.getRandMini(Position.BOTRIGHT), "BOTRIGHT received");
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
        assertEquals(someValid, board.getValidMinis(), "midright and botleft not excluded");
    }

    @Test
    void testTTTBoardGetValidMinisAfterATurn() {
        ArrayList<Position> onevalid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT));
        board.setValidMinis(onevalid);
        assertEquals(onevalid, board.getValidMinis(), "getValidMinis after a turn is inaccurate");

    }


    @Test
    void testTicTacToeBoardSwapMinisSameBoard() {
        board.getMini(Position.TOP).setIsFull();
        board.swapMinis(Position.TOP, Position.TOP);
        assertTrue(board.getMini(Position.TOP).getIsFull(), "TOP is not full after swap with self");
    }

    @Test
    void testTicTacToeBoardSwapMinisTwoBoards() {
        board.getMini(Position.BOTLEFT).setIsFull();
        board.getMini(Position.TOP).placePiece(Position.MIDLEFT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.BOTLEFT, pieceX);
        board.getMini(Position.TOP).placePiece(Position.TOP, pieceX);
        board.getMini(Position.TOP).placePiece(Position.TOPLEFT, pieceX);
        board.swapMinis(Position.TOP, Position.BOTLEFT);

        assertTrue(board.getMini(Position.TOP).getIsFull(), "TOP is not full after swap with self");
        assertFalse(board.getMini(Position.BOTLEFT).getIsFull(), "BOTLEFT is full even after swap");
        assertEquals(board.getMini(Position.BOTLEFT).getEmptyPositions(), new ArrayList<>(Arrays.asList(Position.TOPRIGHT, Position.MID, Position.BOT, Position.BOTRIGHT)), "incorrect empty positions after swap");
    }


    @Test
    void testTicTacToeBoardIsValidMoveValid() {

    }

    @Test
    void testTicTacToeBoardIsValidMoveInvalid() {

    }

}