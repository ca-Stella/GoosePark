package project.data.games.tictactoe;

import com.almasb.fxgl.core.collection.grid.Grid;
import javafx.scene.layout.GridPane;
import project.data.games.AbstractBoard;
import project.data.games.Position;

import java.util.ArrayList;

/**
 * This class is going to serve the purpose of a tic-tac-toe board.
 */

public class TicTacToeBoard extends AbstractBoard {
    private ArrayList<Position> validMiniBoards;  // -2 = all invalid; -1 = ALL valid; 0-8 = specific valid;

    private ArrayList<ArrayList<TicTacToeMiniBoard>> board;      //it says Array in the diagram but that don't work for this
    /**
     * This method is used to check if a move being made is valid or not
     * @return true if the move is valid, else it returns false
     */
    public TicTacToeBoard() {
        this.setGrid(new GridPane());
    }

    /**
     * This method is used to check if the move made is valid or not.
     * @return true if the move is valid, else return is false.
     */
    protected boolean isValidMove(){
        //TODO CODE IMPLEMENTATION
        return true;
    }
    /**
     * Finishes turn and notifies server that the player's turn has ended.
     * @return true if the move is valid, else it returns false
     */
    public void playTurn(){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to swap the mini board after a move has been made and the active mini board should be changed.
     * @param first is the position that the first mini board is at.
     * @param second is the position that the second mini board is at.
     */
    private void swapMinis(int[] first, int[] second) {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to get a random mini board after a mini board is won.
     * @return the int of the mini board to switch to.
     */
    private int[] randMini() {
        return new int[]{1,1};

        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to set the attribute validMini to a new value.
     * @param newMini is the new int that the attribute validMini will be set to.
     */
    private void setValidMini(int[] newMini) {
        //validMini = newMini;
    }
    //TODO SERVER STUFF
}
