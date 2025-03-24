package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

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
    void testTTTBoardGetValidMinisInitial() {
        ArrayList<Position> allValid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT, Position.TOP, Position.TOPRIGHT, Position.MIDLEFT, Position.MID, Position.MIDRIGHT, Position.BOTLEFT, Position.BOT, Position.BOTRIGHT));
        assertEquals(allValid, board.getValidMinis(), "Not all minis are included in validMini at start");
    }

    @Test
    void testTTTBoardGetValidMinisAfterFillingSome() {
        ArrayList<Position> someValid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT, Position.TOP, Position.TOPRIGHT, Position.MIDLEFT, Position.MID, Position.BOT, Position.BOTRIGHT));
        board.getMini(Position.MIDRIGHT).setIsFull(true);
        board.getMini(Position.BOTLEFT).setIsFull(true);
        assertEquals(someValid, board.getValidMinis(), "midright and botleft not excluded");
    }

    @Test
    void testTTTBoardGetValidMinisAfterATurn() {
        ArrayList<Position> onevalid = new ArrayList<Position>(Arrays.asList(Position.TOPLEFT));
        board.setValidMinis(onevalid);
        assertEquals(onevalid, board.getValidMinis(), "getValidMinis after a turn is inaccurate");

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
    void testTTTBoardGetMini() {
        // Get specific mini
    }

    @Test
    void testTTTBoardGetMiniOutOfBounds() {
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
}
