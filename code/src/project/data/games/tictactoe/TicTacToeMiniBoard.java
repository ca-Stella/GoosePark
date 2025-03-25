package project.data.games.tictactoe;

/**
 * This method represents the mini boards that will be used in TicTacToeBoard to make the 3x3 grid of tic-tac-toe boards.
 */

import project.data.games.WinState;
import project.data.games.AbstractBoard;

import java.util.ArrayList;

public class TicTacToeMiniBoard extends AbstractBoard {

    private ArrayList<ArrayList<TicTacToeTile>> miniboard;      //it says Array in the diagram but that don't work for this
    private boolean isFull = false;
    private WinState winstate = WinState.NONE;
    private PieceType winner = null;

    /**
     * This is the constructor for all the TicTacToeMiniBoards.
     */
    public TicTacToeMiniBoard() {

    }

    /**
     * This checks if the move on the miniboard is a valid move or not.
     * @return true if it's a valid move, else returns false
     */
    protected boolean isValidMove(Position pos){
        return true;
    }

    /**
     * Gets the Positions that are empty on the mini board.
     * @return ArrayList of Positions.
     */
    protected ArrayList<Position> getEmptyPositions() {
        return new ArrayList<>();
    }


    /**
     * Get status of this mini board.
     * @return WinState
     */
    public WinState getEndState() {
        return WinState.NONE;
    }

    /**
     * This method is used to get the winner of that mini board.
     * @return the user that won the current mini board.
     */
    public PieceType getWinner() {
        return winner;
    }

    /**
     * Sets the mini board to be marked as full.
     * @return true if the board is full, else returns false.
     */
    public boolean setIsFull() {
        return false;
    }
    /**
     * Check whether the mini board is full.
     * @return true if the board is full, else returns false.
     */
    public boolean getIsFull() {
        return false;
    }

    public boolean placePiece(Position pos, PieceType piece){
        return true;
    }
}