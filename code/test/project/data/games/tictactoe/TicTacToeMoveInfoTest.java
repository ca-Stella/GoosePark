package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMoveInfoTest {

    private TicTacToeMoveInfo moveTopTopLeftX;
    private TicTacToeMoveInfo moveBotRightBotO;
    private TicTacToeMoveInfo moveMidTopRightXSwapMidTopLeft;
    @BeforeEach
    void BeforeEach() {
        moveTopTopLeftX = new TicTacToeMoveInfo(Position.TOP, Position.TOPLEFT, PieceType.X, Position.TOP, Position.TOP);
        moveBotRightBotO = new TicTacToeMoveInfo(Position.BOT, Position.BOTRIGHT, PieceType.O, Position.BOT, Position.BOT);
        moveMidTopRightXSwapMidTopLeft = new TicTacToeMoveInfo(Position.MID, Position.TOPRIGHT, PieceType.X, Position.MID, Position.TOPLEFT);
    }

    @Test
    void testTTTMoveInfoConstructWithString() {
        assertEquals(new TicTacToeMoveInfo("1; 0; 1; 1; 1;"), moveTopTopLeftX, "construct from string Top TopLeft X inaccurate");
        assertEquals(new TicTacToeMoveInfo("7; 8; 0; 7; 7;"), moveBotRightBotO, "construct from string Bot Rightbot O inaccurate");
        assertEquals(new TicTacToeMoveInfo("4; 2; 1; 4; 0;"), moveMidTopRightXSwapMidTopLeft, "construct from string Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void testTTTMoveInfoToString() {
        assertEquals("1; 0; 1; 1; 1;", moveTopTopLeftX.toString(), "toString Top TopLeft X inaccurate");
        assertEquals("7; 8; 0; 7; 7;", moveBotRightBotO.toString(), "toString Bot Rightbot O inaccurate");
        assertEquals("4; 2; 1; 4; 0;", moveMidTopRightXSwapMidTopLeft.toString(), "toString Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void testTTTMoveInfoGetBoardIndexNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertThrows(NullPointerException.class, () -> { Position boardInd = tester.getBoardIndex(); }, "NullPointerException not thrown with getBoardIndex");
    }

    @Test
    void testTTTMoveInfoGetBoardIndexValid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoardIndex(), "getBoardIndex Top TopLeft X inaccurate");
        assertEquals(Position.BOTRIGHT, moveBotRightBotO.getBoardIndex(), "getBoardIndex Bot Rightbot O inaccurate");
        assertEquals(Position.MID, moveMidTopRightXSwapMidTopLeft.getBoardIndex(), "getBoardIndex Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void testTTTMoveInfoGetMiniBoardIndexNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertThrows(NullPointerException.class, () -> { Position miniboardInd = tester.getMiniBoardIndex(); }, "NullPointerException not thrown with getMiniBoardIndex");
    }

    @Test
    void testTTTMoveInfoGetMiniBoardIndexValid() {
        assertEquals(Position.TOPLEFT, moveTopTopLeftX.getMiniBoardIndex(), "getMiniBoardIndex Top TopLeft X inaccurate");
        assertEquals(Position.BOT, moveBotRightBotO.getMiniBoardIndex(), "getMiniBoardIndex Bot Rightbot O inaccurate");
        assertEquals(Position.TOPRIGHT, moveMidTopRightXSwapMidTopLeft.getMiniBoardIndex(), "getMiniBoardIndex Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetPieceNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertThrows(NullPointerException.class, () -> { PieceType p = tester.getPiece(); }, "NullPointerException not thrown with getPiece");
    }

    @Test
    void tesTTTMoveInfoGetPieceValid() {
        assertEquals(PieceType.X, moveTopTopLeftX.getPiece(), "getPiece Top TopLeft X inaccurate");
        assertEquals(PieceType.O, moveBotRightBotO.getPiece(), "getPiece Bot Rightbot O inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetBoard1Valid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoard1(), "getBoard1 Top TopLeft X inaccurate");
        assertEquals(Position.BOTRIGHT, moveBotRightBotO.getBoard1(), "getBoard1 Bot Rightbot O inaccurate");
        assertEquals(Position.MID, moveMidTopRightXSwapMidTopLeft.getBoard1(), "getBoard1 Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }
    @Test
    void tesTTTMoveInfoGetBoard2Valid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoard2(), "getBoard2 Top TopLeft X inaccurate");
        assertEquals(Position.BOTRIGHT, moveBotRightBotO.getBoard2(), "getBoard2 Bot Rightbot O inaccurate");
        assertEquals(Position.TOPLEFT, moveMidTopRightXSwapMidTopLeft.getBoard2(), "getBoard2 Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetBoard1Board2Null() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertThrows(NullPointerException.class, () -> { Position boardInd = tester.getBoard1(); }, "NullPointerException not thrown with getBoard1");
        assertThrows(NullPointerException.class, () -> { Position boardInd = tester.getBoard2(); }, "NullPointerException not thrown with getBoard2");
    }

    @Test
    void testTTTMoveInfoSetBoardIndex() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        tester.setBoardIndex(Position.TOP);

        assertEquals(Position.TOP, tester.getBoardIndex(), "setBoardIndex inaccurate");
    }

    @Test
    void tesTTTMoveInfoSetMiniBoardIndex() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo("1; 0; 1; 1; 1;");
        tester.setMiniBoardIndex(Position.MIDLEFT);
        assertEquals(Position.MIDLEFT, tester.getMiniBoardIndex(), "SetMiniBoardIndex MIDLEFT inaccurate");
    }

    @Test
    void tesTTTMoveInfoSetPiece() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        tester.setPiece(PieceType.X);
        assertEquals(PieceType.X, tester.getPiece(), "SetPiece X inaccurate");
        tester.setPiece(PieceType.O);
        assertEquals(PieceType.O, tester.getPiece(), "SetPiece O inaccurate");
    }


    @Test
    void tesTTTMoveInfoSetBoard1() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        tester.setBoard1(Position.MIDLEFT);
        assertEquals(Position.MIDLEFT, tester.getBoard1(), "SetBoard1 MIDLEFT inaccurate");
    }

    @Test
    void tesTTTMoveInfoSetBoard2() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        tester.setBoard2(Position.BOTRIGHT);
        assertEquals(Position.BOTRIGHT, tester.getBoard2(), "SetBoard2 BOTRIGHT inaccurate");
    }



}