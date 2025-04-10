package project.data.games.connect_four;

import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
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
    void checkWinTest() {
        // Simulate a horizontal win for 'X'
        board.dropPiece(0, ChipType.RED,true,null);
        board.dropPiece(1, ChipType.RED,true,null);
        board.dropPiece(2,ChipType.RED,true,null);
        board.dropPiece(3,ChipType.RED,true,null);

        assertSame(WinState.WIN, gameLogic.getGameEndState());
    }

    @Test
    void updateBoardTest() {
        board.dropPiece(0, ChipType.RED,true,null);
        gameLogic.updateBoard();
        assertNotNull(gameLogic.getBoard().getTile(0, 6));
    }

    @Test
    void receiveMoveTest() {
        //server.get???
        //update the board to current state, nothing on board
        gameLogic.updateBoard();
        Connect4Board old_board = gameLogic.getBoard();
        //change to board
        board.dropPiece(0, ChipType.RED,true,null);
        //update changes
        gameLogic.updateBoard();

        assertNotEquals( old_board,this.board);
    }

    @Test
    void checkDrawTest() {
    //update empty board in the server
    gameLogic.updateBoard();
        assertSame(WinState.TIE, gameLogic.getGameEndState());
    }

    @Test
    void checkWin1(){
        board.setTile(0,0, ChipType.GREEN, true);
        board.setTile(0,1, ChipType.GREEN, true);
        board.setTile(0,2, ChipType.GRAVITY, true);
        board.setTile(0,3, ChipType.BOMB, true);
        assertEquals(gameLogic.checkWin(), ChipType.GREEN);
    }

    @Test
    void checkWin2(){
        board.setTile(0,4,ChipType.GREEN, true);
        board.setTile(1,3,ChipType.GREEN, true);
        board.setTile(2,2,ChipType.GREEN, true);
        board.setTile(3,1,ChipType.GREEN, true);

        board.setTile(3,2,ChipType.RED, false);
        board.setTile(3,3,ChipType.RED, false);
        board.setTile(3,4,ChipType.RED, false);
        board.setTile(3,5,ChipType.RED, false);

        System.out.println(board);
        assertEquals(gameLogic.checkWin(), ChipType.NONE);
        assertEquals(gameLogic.getGameEndState(),WinState.TIE);
    }
}
