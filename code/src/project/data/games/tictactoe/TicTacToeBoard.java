package project.data.games.tictactoe;

import project.data.games.AbstractBoard;

import java.util.ArrayList;

/**
 * TicTacToeMiniBoard
 *
 * This class represents the whole main tic-tac-toe board, made up of 3x3 mini boards.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeBoard extends AbstractBoard {
    private ArrayList<Position> validMiniBoards;  // -2 = all invalid; -1 = ALL valid; 0-8 = specific valid;

    private ArrayList<ArrayList<TicTacToeMiniBoard>> board;      //it says Array in the diagram but that don't work for this


    public TicTacToeBoard() {

    }

    /**
     * This method is used to check if the move made is valid or not.
     *
     * @param boardPos Position of miniboard within the big board
     * @param miniPos Position of tile wihtin the miniboard
     *
     * @return true if the move is valid, else return is false.
     */
    protected boolean isValidMove(Position boardPos, Position miniPos){
        //TODO CODE IMPLEMENTATION
        return true;
    }


    /**
     * Swaps two minis when a miniboard has been taken by a player.
     *
     * @param first Position of the first miniboard.
     * @param second Position of the other miniboard.
     */
    public void swapMinis(Position first, Position second) {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * Gets a random mini board after a mini board is won to swap with.
     * Uses getRandMiniIndex to get a value between 0-8, checks it is not the index of the board we are swapping with.
     *
     * @return Position of the randomly selected miniboard.
     */
    public Position getRandMini(Position pos) {
        return Position.TOP;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * Gets random integer in the range of 0-8.
     * @return Random integer.
     */
    private int getRandMiniIndex() {
        return 0;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * Set validMiniBoards to the currently valid mini boards' positions that player can select from.
     *
     * @param positions ArrayList of valid mini boards' positions that the player can choose from.
     */
    public void setValidMinis(ArrayList<Position> positions) {

    }

    /**
     * Get currently valid mini boards. Checks which mini boards are valid when called.
     *
     * @return ArrayList of valid mini boards' positions that the player can choose from.
     */
    public ArrayList<Position> getValidMinis() {
        return this.validMiniBoards;
    }


    /**
     * Gets the mini board at a specific position within the tic-tac-toe board.
     *
     * @param position Position of miniboard (within the board) that we want
     */
    public TicTacToeMiniBoard getMini(Position position) {
        // TODO IDK if this works hehe
        return this.board.get(position.getCol()).get(position.getRow());
    }

}
