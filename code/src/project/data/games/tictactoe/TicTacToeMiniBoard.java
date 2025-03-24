package project.data.games.tictactoe;

/**
 * This method represents the mini boards that will be used in TicTacToeBoard to make the 3x3 grid of tic-tac-toe boards.
 */

import project.data.games.WinState;
import project.data.games.AbstractBoard;
import project.data.authentication.User;

import java.util.ArrayList;

public class TicTacToeMiniBoard extends AbstractBoard {

    private final TicTacToeBoard parent;
    private ArrayList<ArrayList<TicTacToeTile>> miniboard;      //it says Array in the diagram but that don't work for this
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
     * This checks if the move on the miniboard is a valid move or not.
     * @return true if it's a valid move, else returns false
     */
    protected boolean isValidMove(Position pos){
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
     * Get status of this mini board.
     * @return WinState
     */
    public WinState getState() {
        return WinState.NONE;
    }


    /**
     * This method is used to check if the mini board is full.
     * @return true if the board is full, else returns false.
     */
    public boolean isFull() {
        return false;
    }

    public void setIsFull(boolean isFull) {
        this.isFull = isFull;
    }

    public boolean placePiece(Position pos){
        return true;
    }

    public TicTacToeBoard getParent(){
        return this.parent;
    }
}
