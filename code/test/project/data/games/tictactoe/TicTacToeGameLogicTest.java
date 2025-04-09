package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.WinState;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeGameLogicTest {
    private TicTacToeGameLogic game;
    private TicTacToeBoard board;
    private PieceType pieceX;

    @BeforeEach
    void BeforeEach() {
        pieceX = PieceType.X;
        game = new TicTacToeGameLogic(pieceX);
        board = game.getBoard();
    }


    @Test
    void  testTTTGameLogicCheckGameEndTiedGame() {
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
    void  testTTTGameLogicGetGameEndStateOngoing() {
        assertEquals(game.getGameEndState(), WinState.NONE);
    }


    @Test
    void  testTTTGameLogicGetGameEndStateWin() {
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.TOPLEFT, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.MIDLEFT).placePiece(Position.BOTRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.MID, PieceType.X);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTLEFT, PieceType.X);
        assertEquals(game.getGameEndState(), WinState.WIN);
    }


    @Test
    void  testTTTGameLogicGetGameEndStateLoss() {
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.O);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.O);
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.MIDLEFT).placePiece(Position.TOPLEFT, PieceType.O);
        board.getMini(Position.MIDLEFT).placePiece(Position.MID, PieceType.O);
        board.getMini(Position.MIDLEFT).placePiece(Position.BOTRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.MID, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTLEFT, PieceType.O);
        assertEquals(game.getGameEndState(), WinState.LOSE);
    }

    @Test
    void  testTTTGameLogicGetGameEndStateTie() {
        board.getMini(Position.TOPLEFT).setIsFull();
        board.getMini(Position.TOP).setIsFull();
        board.getMini(Position.TOPRIGHT).setIsFull();
        board.getMini(Position.MIDLEFT).setIsFull();
        board.getMini(Position.MID).setIsFull();
        board.getMini(Position.MIDRIGHT).setIsFull();
        board.getMini(Position.BOTLEFT).setIsFull();
        board.getMini(Position.BOT).setIsFull();
        board.getMini(Position.BOTRIGHT).setIsFull();
        assertEquals(game.getGameEndState(), WinState.TIE);
    }

    @Test
    void testTTTGameLogicUpdateBoard() {
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("4 4 1 4 4");
        game.updateBoard(moveInfo);
        assertFalse(board.getMini(Position.MID).placePiece(Position.MID, pieceX));
    }

    @Test
    void  testTTTGameLogicIsValidMoveValid() {
        assertTrue(board.isValidMove(Position.MID, Position.MID));
    }

    @Test
    void  testTTTGameLogicIsValidMoveInvalid_PositionTaken() {
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("4 4 1 4 4");
        game.updateBoard(moveInfo);
        TicTacToeMiniBoard miniBoard = board.getMini(Position.MID);
        assertFalse(game.isValidMove(Position.MID, miniBoard));
    }

    @Test
    void testTTTGameLogicIsValidMoveInvalid_InvalidBoard() {
        TicTacToeMoveInfo moveInfo1 = new TicTacToeMoveInfo("4 4 1 4 4");
        game.updateBoard(moveInfo1);
        TicTacToeMoveInfo moveInfo2 = new TicTacToeMoveInfo("4 2 1 4 4");
        game.updateBoard(moveInfo2);    //this should not update the board as middle board is not a valid mini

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

        assertTrue(board.getMiniByPos(Position.TOP).getIsFull(), "TOP is not full after swap with self");
        assertFalse(board.getMiniByPos(Position.BOTLEFT).getIsFull(), "BOTLEFT is full even after swap");
        assertEquals(board.getMiniByPos(Position.BOTLEFT).getEmptyPositions(), new ArrayList<>(Arrays.asList(Position.TOPRIGHT, Position.MID, Position.BOT, Position.BOTRIGHT)), "incorrect empty positions after swap");
    }

    @Test
    void testTicTacToeGameLogicWillMiniWinTrue() {
        board.getMini(Position.MID).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        assertTrue(game.willMiniWin(Position.MID, Position.BOT, PieceType.X));
    }

    @Test
    void testTicTacToeGameLogicWillMiniWinFalse() {
        board.getMini(Position.MID).placePiece(Position.TOP, PieceType.X);
        board.getMini(Position.MID).placePiece(Position.MID, PieceType.X);
        assertFalse(game.willMiniWin(Position.MID, Position.BOT, PieceType.O));
    }

    @Test
    void testTicTacToeGameLogicTestingNewValid(){
        board.getMini(Position.MID).setIsFull();
        board.getMini(Position.MIDRIGHT).setIsFull();
        board.getMini(Position.MIDLEFT).setIsFull();
        board.getMini(Position.BOTRIGHT).setIsFull();
        board.getMini(Position.TOPRIGHT).setIsFull();
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("1 4 1 1 2");
        game.updateBoard(moveInfo);
        ArrayList<Position> validMini = new ArrayList<>(Arrays.asList(Position.TOPLEFT, Position.TOP, Position.BOTLEFT,Position.BOT));
        assertEquals(validMini, board.getValidMinis());
    }

    @Test
    void testTicTacToeGameLogicUpdateBoardMoveInInvalidBoard(){
        TicTacToeMoveInfo moveInfo1 = new TicTacToeMoveInfo("4 1 1 4 4");
        game.updateBoard(moveInfo1);
        assertTrue(board.isValidMove(Position.MID, Position.MID));
        TicTacToeMoveInfo moveInfo2 = new TicTacToeMoveInfo("4 2 0 1 1");
        game.updateBoard(moveInfo2);
    }

    @Test
    void testTTTGameLogicUpdateBoard2(){
        board.swapMinis(Position.MID, Position.MIDLEFT);
        TicTacToeMoveInfo moveInfo1 = new TicTacToeMoveInfo("4 1 1 4 4");
        game.updateBoard(moveInfo1);

    }

    @Test
    void testTTTGameLogicDoubleWin(){
        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTRIGHT, PieceType.O);

        board.getMini(Position.BOTRIGHT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOTRIGHT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOTRIGHT).placePiece(Position.BOTRIGHT, PieceType.O);

        board.getMini(Position.BOT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOT).placePiece(Position.BOTRIGHT, PieceType.O);

        board.getMini(Position.TOP).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.BOTRIGHT, PieceType.X);

        assertEquals(game.getGameEndState(), WinState.TIE);
    }

    @Test
    void testTTTGameLogicPlayerWinO(){
        game = new TicTacToeGameLogic(PieceType.O);
        board = game.getBoard();

        board.getMini(Position.BOTLEFT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOTLEFT).placePiece(Position.BOTRIGHT, PieceType.O);

        board.getMini(Position.BOTRIGHT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOTRIGHT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOTRIGHT).placePiece(Position.BOTRIGHT, PieceType.O);

        board.getMini(Position.BOT).placePiece(Position.TOPRIGHT, PieceType.O);
        board.getMini(Position.BOT).placePiece(Position.MIDRIGHT, PieceType.O);
        board.getMini(Position.BOT).placePiece(Position.BOTRIGHT, PieceType.O);

        assertEquals(game.getGameEndState(), WinState.WIN);
    }

    @Test
    void testTTTGameLogicPlayerLoseO(){
        game = new TicTacToeGameLogic(PieceType.O);
        board = game.getBoard();

        board.getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPLEFT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.TOPRIGHT).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOPRIGHT).placePiece(Position.BOTRIGHT, PieceType.X);

        board.getMini(Position.TOP).placePiece(Position.TOPRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.MIDRIGHT, PieceType.X);
        board.getMini(Position.TOP).placePiece(Position.BOTRIGHT, PieceType.X);

        assertEquals(game.getGameEndState(), WinState.LOSE);
    }

//    @Test
//    void testTTTGameLogicPlayer
}