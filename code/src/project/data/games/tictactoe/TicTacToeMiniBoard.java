package project.data.games.tictactoe;

/**
 * This method represents the mini boards that will be used in TicTacToeBoard to make the 3x3 grid of tic-tac-toe boards.
 */

import project.data.games.WinState;
import project.data.games.AbstractBoard;
import project.data.authentication.User;

import java.util.ArrayList;

public class TicTacToeMiniBoard extends AbstractBoard {

    private TicTacToeBoard parent;
    private ArrayList<TicTacToeTile> miniboard;      //it says Array in the diagram but that don't work for this
    private boolean isFull = false;
    private WinState winstate = WinState.NONE;
    private User winner = null;

    /**
     * This is the constructor for all the TicTacToeMiniBoards and the TicTacToeBoard.
     * @param parent is the parent of the MiniBoard.
     */
    public TicTacToeMiniBoard(TicTacToeBoard parent) {
//        this.setGrid(new GridPane());
        this.parent = parent;
    }

    /**
     * This checks if the move bard on the miniboard is a valid move or not.
     * @return true if it's a valid move, else returns false
     */
    protected boolean isValidMove(){
        return true;
    }

    /**
     * This method is used to get all tiles that are empty on the mini board.
     * @return the arrayList of all the tiles that are empty.
     */
    protected ArrayList<TicTacToeTile> getEmptyIndices() {
        return new ArrayList<>();
    }

    /**
     * This method is used to get the winner of that mini board.
     * @return the user that won the current mini board.
     */
    public User getWinner() {
        return winner;
    }

    /**
     * This method returns if the mini board is won or not.
     * @return true if the mini board is won, else return true.
     */
    public boolean isWon() {
        return false;
    }

    /**
     * This method is used to check if the mini board is full.
     * @return true if the board is full, else returns false.
     */
    public boolean isFull() {
        return false;
    }

    public boolean placePiece(int row, int col){
        return true;
    }
}
