package project.data.games.tictactoe;

import javafx.scene.layout.GridPane;
import project.data.games.AbstractBoard;

import java.util.ArrayList;

/**
 * This class is going to serve the purpose of a tic-tac-toe board.
 */

public class TicTacToeBoard extends AbstractBoard {
    private ArrayList<Position> validMiniBoards;  // -2 = all invalid; -1 = ALL valid; 0-8 = specific valid;

    private ArrayList<ArrayList<TicTacToeMiniBoard>> board;      //it says Array in the diagram but that don't work for this


    public TicTacToeBoard() {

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
     * Swaps two minis when a miniboard has been taken by a player.
     *
     * @param first Position of the first miniboard.
     * @param second Position of the other miniboard.
     */
    private void swapMinis(int[] first, int[] second) {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to get a random mini board after a mini board is won to swap with.
     * @return Position of the randomly selected miniboard.
     */
    private Position randMini() {
        return Position.TOP;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * Set validMiniBoards to the currently valid mini boards' positions that player can select from.
     *
     * @param positions ArrayList of valid mini boards' positions that the player can choose from.
     */
    private void setValidMinis(ArrayList<Position> positions) {

    }

    /**
     * Get currently valid mini boards.
     *
     * @return ArrayList of valid mini boards' positions that the player can choose from.
     */
    private ArrayList<Position> getValidMinis() {
        return this.validMiniBoards;
    }


    /**
     * Get the mini board at a specific position within the tictactoe board.
     *
     * @param position Position of miniboard (Within board) that we want
     */
    public TicTacToeMiniBoard getMini(Position position) {
        // TODO IDK if this works hehe
        return this.board.get(position.getCol()).get(position.getRow());
    }

}
