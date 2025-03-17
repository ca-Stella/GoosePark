package project.data.games.tictactoe;

import com.almasb.fxgl.core.collection.grid.Grid;
import javafx.scene.layout.GridPane;
import project.data.games.AbstractBoard;

import java.util.ArrayList;

/**
 * This class is going to serve the purpose of a tic-tac-toe board.
 */

public class TicTacToeBoard extends AbstractBoard {

    private ArrayList<ArrayList<TicTacToeTile>> board;      //it says Array in the diagram but that don't work for this
    /**
     * This method is used to check if a move being made is valid or not
     * @return true if the move is valid, else it returns false
     */
    public TicTacToeBoard() {
        this.setGrid(new GridPane());
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                GridPane miniGridPane = new GridPane();
                for (int row = 0; row < 3; row++) {
                    for (int col = 0; col < 3; col++) {
                        TicTacToeTile tile = new TicTacToeTile();
                        miniGridPane.add(tile.button, col, row);
                    }
                }
                this.getGrid().add(miniGridPane, j, i);
            }
        }
    }

    protected boolean isValidMove(){
        //TODO CODE IMPLEMENTATION
        return true;
    }

    public void playTurn(){
        //TODO CODE IMPLEMENTATION
    }
}
