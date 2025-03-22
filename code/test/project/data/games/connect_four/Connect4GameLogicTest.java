package project.data.games.connect_four;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Connect4GameLogicTest {

    private Connect4Board board;
    private Connect4GameLogic gameLogic;

    @BeforeEach
    public void checkWin(){
        board = new Connect4Board();

    }
    @AfterEach
    public void tearDown(){
        board = null;
    }

    @Test
    void checkWinTest() {
        // Simulate a horizontal win for 'X'
        board.dropPiece(0, ChipType.RED);
        board.dropPiece(1, ChipType.RED);
        board.dropPiece(3,ChipType.RED);
        board.dropPiece(4,ChipType.RED);

        assertTrue( gameLogic.checkWin(), "RED WINS");
    }

    @Test
    void updateBoardTest() {
        // Simulate a horizontal win for 'X'
        board.dropPiece(0, ChipType.RED);
        board.dropPiece(1, ChipType.RED);
        board.dropPiece(3,ChipType.RED);
        board.dropPiece(4,ChipType.RED);

        assertTrue( gameLogic.checkWin(), "RED WINS");
    }

    @Test
    void receiveBoardTest() {
        // Simulate a horizontal win for 'X'
        board.dropPiece(0, ChipType.RED);
        board.dropPiece(1, ChipType.RED);
        board.dropPiece(3,ChipType.RED);
        board.dropPiece(4,ChipType.RED);

        assertTrue( gameLogic.checkWin(), "RED WINS");
    }

    @Test
    void checkDrawTest() {
        // Simulate a horizontal win for 'X'
        board.dropPiece(0, ChipType.RED);
        board.dropPiece(1, ChipType.RED);
        board.dropPiece(3,ChipType.RED);
        board.dropPiece(4,ChipType.RED);

        assertTrue( gameLogic.checkWin(), "RED WINS");
    }

}
