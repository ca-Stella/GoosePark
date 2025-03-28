package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeGameLogicTest {
    private TicTacToeGameLogic game;
    private TicTacToeBoard board;
    private PieceType pieceX;

    @BeforeEach
    void BeforeEach() {
        game = new TicTacToeGameLogic();
        board = game.getBoard();
        pieceX = PieceType.X;
    }

    @Test
    void  testTTTGameLogicCheckGameEndOngoingGame() {
    }

    @Test
    void  testTTTGameLogicCheckGameEndWinningGame() {
    }


    @Test
    void  testTTTGameLogicCheckGameEndTiedGame() {
    }

    @Test
    void  testTTTGameLogicGetGameEndStateOngoing() {
    }


    @Test
    void  testTTTGameLogicGetGameEndStateWin() {
    }


    @Test
    void  testTTTGameLogicGetGameEndStateLoss() {
    }

    @Test
    void  testTTTGameLogicGetGameEndStateTie() {
    }

    @Test
    void  testTTTGameLogicUpdateBoardWithValidMove() {
        //TODO IDK
    }

    @Test
    void  testTTTGameLogicUpdateBoardWithInvalidMove() {
        //TODO IDK
    }

    @Test
    void  testTTTGameLogicIsValidMoveValid() {
    }

    @Test
    void  testTTTGameLogicIsValidMoveInvalid_reason1icantthinkof() {
        // TODO CHANGE NAME WITH VALID REASON FOR INVALID
    }

    @Test
    void  testTTTGameLogicIsValidMoveInvalid_reason2icantthinkof() {
        // TODO CHANGE NAME WITH VALID REASON FOR INVALID #2
    }

    @Test
    void  testTTTGameLogicPlayTurnValidOwnMove() {
    }

    @Test
    void  testTTTGameLogicPlayTurnValidOpponentMove() {
    }

    @Test
    void  testTTTGameLogicPlayTurnInvalid() {
    }


    @Test
    void testTTTBoardGetRandMini() {
        // Can we even get the boards?
        assertNotNull(game.getRandMiniPosition(Position.TOP), "TOP");
        assertNotNull(game.getRandMiniPosition(Position.TOPLEFT), "TOPLEFT");
        assertNotNull(game.getRandMiniPosition(Position.TOPRIGHT), "TOPRIGHT");
        assertNotNull(game.getRandMiniPosition(Position.MIDLEFT), "MIDLEFT");
        assertNotNull(game.getRandMiniPosition(Position.MID), "MID");
        assertNotNull(game.getRandMiniPosition(Position.MIDRIGHT), "MIDRIGHT");
        assertNotNull(game.getRandMiniPosition(Position.BOTLEFT), "BOTLEFT");
        assertNotNull(game.getRandMiniPosition(Position.BOT), "BOT");
        assertNotNull(game.getRandMiniPosition(Position.BOTRIGHT), "BOTRIGHT");

        // Did we get a different board than the one specified?
        assertNotEquals(board.getMini(Position.TOPLEFT), game.getRandMiniPosition(Position.TOPLEFT), "TOPLEFT received");
        assertNotEquals(board.getMini(Position.TOP), game.getRandMiniPosition(Position.TOP), "TOP received");
        assertNotEquals(board.getMini(Position.TOPRIGHT), game.getRandMiniPosition(Position.TOPRIGHT), "TOPRIGHT received");
        assertNotEquals(board.getMini(Position.MIDLEFT), game.getRandMiniPosition(Position.MIDLEFT), "MIDLEFT received");
        assertNotEquals(board.getMini(Position.MID), game.getRandMiniPosition(Position.MID), "MID received");
        assertNotEquals(board.getMini(Position.MIDRIGHT), game.getRandMiniPosition(Position.MIDRIGHT), "MIDRIGHT received");
        assertNotEquals(board.getMini(Position.BOTLEFT), game.getRandMiniPosition(Position.BOTLEFT), "BOTLEFT received");
        assertNotEquals(board.getMini(Position.BOT), game.getRandMiniPosition(Position.BOT), "BOT received");
        assertNotEquals(board.getMini(Position.BOTRIGHT), game.getRandMiniPosition(Position.BOTRIGHT), "BOTRIGHT received");
    }


    @Test
    void testTicTacToeGameLogicSwapMinisSameBoard() {
        board.getMini(Position.TOP).setIsFull();
        board.swapMinis(Position.TOP, Position.TOP);
        assertTrue(board.getMini(Position.TOP).getIsFull(), "TOP is not full after swap with self");
    }

    @Test
    void testTicTacToeGameLogicSwapMinisTwoBoards() {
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
}