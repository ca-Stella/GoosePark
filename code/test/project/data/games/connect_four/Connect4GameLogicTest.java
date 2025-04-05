package project.data.games.connect_four;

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

        this.board = new Connect4Board(new GridPane(), ChipType.GREEN);
        this.gameLogic = new Connect4GameLogic(board,"rules bby");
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
        board.dropPiece(2,ChipType.RED);
        board.dropPiece(3,ChipType.RED);

        assertSame(WinState.WIN, gameLogic.getGameEndState());
    }

    @Test
    void updateBoardTest() {
        board.dropPiece(0, ChipType.RED);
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
        board.dropPiece(0, ChipType.RED);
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
        board.setTile(0,2, ChipType.GREEN, true);
        board.setTile(0,3, ChipType.GREEN, true);
        System.out.println(board);
        assertTrue(gameLogic.checkWin());
    }
}
