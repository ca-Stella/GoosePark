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
    void testTicTacToeBoardIsValidMoveValid() {
        assertTrue(board.isValidMove(Position.TOPLEFT, Position.MIDLEFT));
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

        //TODO how the fuck does this not work, check the code for make Valid Mini

        assertEquals(someValid, board.makeValidMini(), "midright and botleft not excluded");
    }

    @Test
    void testTTTBoardGetValidMinisAfterATurn() {
        ArrayList<Position> onevalid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT));
        board.setValidMinis(onevalid);
        assertEquals(onevalid, board.getValidMinis(), "getValidMinis after a turn is inaccurate");

    }


}