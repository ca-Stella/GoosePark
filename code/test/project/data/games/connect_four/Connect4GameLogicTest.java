package project.data.games.connect_four;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.WinState;
import project.net.Server;

import static org.junit.jupiter.api.Assertions.*;

public class Connect4GameLogicTest {

    private Connect4Board board;
    private Connect4GameLogic gameLogic;

    private Server server;

    @BeforeEach
    public void setUp(){
        this.gameLogic = new Connect4GameLogic(true);
        this.board = gameLogic.getBoard();
    }
    @AfterEach
    public void tearDown(){
        board = null;
    }

    @Test
    void checkWin1(){
        board.setTile(0,0, ChipType.GREEN, true);
        board.setTile(0,1, ChipType.GREEN, true);
        board.setTile(0,2, ChipType.GRAVITY, true);
        board.setTile(0,3, ChipType.BOMB, true);

        assertEquals(gameLogic.checkWin(), ChipType.GREEN);
        assertEquals(gameLogic.getGameEndState(), WinState.WIN);
    }

    @Test
    void checkWin2(){
        board.setTile(0,4,ChipType.GRAVITY, true);
        board.setTile(1,3,ChipType.BOMB, true);
        board.setTile(2,2,ChipType.GREEN, true);
        board.setTile(3,1,ChipType.GRAVITY, true);

        assertEquals(gameLogic.checkWin(), ChipType.GREEN);
        assertEquals(gameLogic.getGameEndState(),WinState.WIN);
    }

    @Test
    void checkWin3(){
        board.setTile(0,0, ChipType.GREEN, true);
        board.setTile(1,0, ChipType.GREEN, true);
        board.setTile(2,0, ChipType.GRAVITY, true);
        board.setTile(3,0, ChipType.BOMB, true);

        assertEquals(gameLogic.checkWin(), ChipType.GREEN);
        assertEquals(gameLogic.getGameEndState(), WinState.WIN);
    }

    @Test
    void checkWin4(){
        board.setTile(0,1,ChipType.GRAVITY, true);
        board.setTile(1,2,ChipType.BOMB, true);
        board.setTile(2,3,ChipType.GREEN, true);
        board.setTile(3,4,ChipType.GRAVITY, true);

        assertEquals(gameLogic.checkWin(), ChipType.GREEN);
        assertEquals(gameLogic.getGameEndState(),WinState.WIN);
    }

    @Test
    void checkWin5(){
        board.setTile(5,5,ChipType.RED,false);
        board.setTile(6,6,ChipType.RED, false);

        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.NONE);
    }

    @Test
    void checkWin6(){
        board.setTile(5,6,ChipType.RED,false);
        board.setTile(6,6,ChipType.RED, false);

        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.NONE);
    }

    @Test
    void checkWin7(){
        board.setTile(6,5,ChipType.RED,false);
        board.setTile(6,6,ChipType.RED, false);

        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.NONE);
    }

    @Test
    void checkWin8(){
        board.setTile(6,0,ChipType.RED,false);
        board.setTile(5,1,ChipType.RED, false);

        System.out.println(board);

        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.NONE);
    }

    @Test
    void checkWin9(){
        board.setTile(0,1,ChipType.GREEN, true);
        board.setTile(1,2,ChipType.GREEN, true);
        board.setTile(2,3,ChipType.GREEN, true);
        board.setTile(3,4,ChipType.GREEN, true);

        board.setTile(1,3,ChipType.RED, false);
        board.setTile(2,2,ChipType.RED, false);
        board.setTile(3,1,ChipType.RED, false);
        board.setTile(4,0,ChipType.RED, false);

        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.TIE);
    }

    @Test
    void checkWin10(){
        board.setTile(1,3,ChipType.RED, false);
        board.setTile(2,2,ChipType.RED, false);
        board.setTile(3,1,ChipType.RED, false);
        board.setTile(4,0,ChipType.RED, false);

        assertEquals(gameLogic.checkWin(), ChipType.RED);
        assertEquals(gameLogic.getGameEndState(), WinState.LOSE);
    }

    @Test
    void checkWin11(){
        board.setTile(0,0,ChipType.GREEN,true);
        board.setTile(0,1,ChipType.GREEN,true);
        board.setTile(0,2,ChipType.GREEN,true);
        board.setTile(0,3,ChipType.RED,false);
        board.setTile(0,4,ChipType.RED,false);
        board.setTile(0,5,ChipType.RED,false);
        board.setTile(0,6,ChipType.GREEN,true);

        //This should return a tie as when you place a piece in the board, it gets placed at the "bottom" of the column
        //which is the last value so if values at the first element are full, then it assumes that the cells below it
        //are occupied as well because that's how the game works, I am just setting the top tile as occupied so this
        //simulates how a full board would look like.
        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(), WinState.TIE);
    }
}
