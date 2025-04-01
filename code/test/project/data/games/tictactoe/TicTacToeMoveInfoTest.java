package project.data.games.tictactoe;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMoveInfoTest {

    TicTacToeMoveInfo moveTopTopLeftX = new TicTacToeMoveInfo(Position.TOP, Position.TOPLEFT, PieceType.X, Position.TOP, Position.TOP);
    TicTacToeMoveInfo moveBotBotRightO = new TicTacToeMoveInfo(Position.BOT, Position.BOTRIGHT, PieceType.O, Position.BOT, Position.BOT);
    TicTacToeMoveInfo moveMidTopRightXSwapMidTopLeft = new TicTacToeMoveInfo(Position.MID, Position.TOPRIGHT, PieceType.X, Position.MID, Position.TOPLEFT);

    @Test
    void testTTTMoveInfoConstructWithString() {
        TicTacToeMoveInfo moveInfo1 = new TicTacToeMoveInfo("1 0 1 1 1");
        TicTacToeMoveInfo moveInfo2 = new TicTacToeMoveInfo("7 8 0 7 7");
        TicTacToeMoveInfo moveInfo3 = new TicTacToeMoveInfo("4 2 1 4 0");
        assertTrue(moveTopTopLeftX.equals(moveInfo1));
        assertTrue(moveBotBotRightO.equals(moveInfo2));
        assertTrue(moveMidTopRightXSwapMidTopLeft.equals(moveInfo3));
    }

    @Test
    void testTTTMoveInfoToString() {
        assertEquals("1 0 1 1 1", moveTopTopLeftX.toString(), "toString Top TopLeft X inaccurate");
        assertEquals("7 8 0 7 7", moveBotBotRightO.toString(), "toString Bot Rightbot O inaccurate");
        assertEquals("4 2 1 4 0", moveMidTopRightXSwapMidTopLeft.toString(), "toString Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void testTTTMoveInfoGetBoardIndexNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertNull(tester.getBoardIndex());
    }

    @Test
    void testTTTMoveInfoGetBoardIndexValid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoardIndex(), "getBoardIndex Top TopLeft X inaccurate");
        assertEquals(Position.BOT, moveBotBotRightO.getBoardIndex(), "getBoardIndex Bot Rightbot O inaccurate");
        assertEquals(Position.MID, moveMidTopRightXSwapMidTopLeft.getBoardIndex(), "getBoardIndex Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void testTTTMoveInfoGetMiniBoardIndexNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertNull(tester.getMiniBoardIndex());
    }

    @Test
    void testTTTMoveInfoGetMiniBoardIndexValid() {
        assertEquals(Position.TOPLEFT, moveTopTopLeftX.getMiniBoardIndex(), "getMiniBoardIndex Top TopLeft X inaccurate");
        assertEquals(Position.BOTRIGHT, moveBotBotRightO.getMiniBoardIndex(), "getMiniBoardIndex Bot Rightbot O inaccurate");
        assertEquals(Position.TOPRIGHT, moveMidTopRightXSwapMidTopLeft.getMiniBoardIndex(), "getMiniBoardIndex Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetPieceNull() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertNull(tester.getPiece());
    }

    @Test
    void tesTTTMoveInfoGetPieceValid() {
        assertEquals(PieceType.X, moveTopTopLeftX.getPiece(), "getPiece Top TopLeft X inaccurate");
        assertEquals(PieceType.O, moveBotBotRightO.getPiece(), "getPiece Bot Rightbot O inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetBoard1Valid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoard1(), "getBoard1 Top TopLeft X inaccurate");
        assertEquals(Position.BOT, moveBotBotRightO.getBoard1(), "getBoard1 Bot Rightbot O inaccurate");
        assertEquals(Position.MID, moveMidTopRightXSwapMidTopLeft.getBoard1(), "getBoard1 Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }
    @Test
    void tesTTTMoveInfoGetBoard2Valid() {
        assertEquals(Position.TOP, moveTopTopLeftX.getBoard2(), "getBoard2 Top TopLeft X inaccurate");
        assertEquals(Position.BOT, moveBotBotRightO.getBoard2(), "getBoard2 Bot Rightbot O inaccurate");
        assertEquals(Position.TOPLEFT, moveMidTopRightXSwapMidTopLeft.getBoard2(), "getBoard2 Mid TopRight X Swap Mid with TopLeft TopLeft inaccurate");
    }

    @Test
    void tesTTTMoveInfoGetBoard1Board2Null() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        assertNull(tester.getBoard1());
        assertNull(tester.getBoard2());
    }

    @Test
    void testTTTMoveInfoSetBoardIndex() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo();
        tester.setBoardIndex(Position.TOP);

        assertEquals(Position.TOP, tester.getBoardIndex(), "setBoardIndex inaccurate");
    }

    @Test
    void tesTTTMoveInfoSetMiniBoardIndex() {
        TicTacToeMoveInfo tester = new TicTacToeMoveInfo("1 0 1 1 1");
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

    @Test
    void testTTTMoveInfoConstructFalse1(){
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("2 0 1 1 1");
        assertFalse(moveTopTopLeftX.equals(moveInfo));
    }

    @Test
    void testTTTMoveInfoConstructFalse2(){
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("1 1 1 1 1");
        assertFalse(moveTopTopLeftX.equals(moveInfo));
    }

    @Test
    void testTTTMoveInfoConstructFalse3(){
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("1 0 0 1 1");
        assertFalse(moveTopTopLeftX.equals(moveInfo));
    }

    @Test
    void testTTTMoveInfoConstructFalse4(){
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("1 0 1 2 1");
        assertFalse(moveTopTopLeftX.equals(moveInfo));
    }

    @Test
    void testTTTMoveInfoConstructFalse5(){
        TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo("1 0 1 1 2");
        assertFalse(moveTopTopLeftX.equals(moveInfo));
    }
}