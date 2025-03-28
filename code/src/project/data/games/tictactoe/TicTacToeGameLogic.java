package project.data.games.tictactoe;



/**
 * TicTacToeGameLogic
 *
 * This class holds the main functionality of tic-tac-toe game, including the board.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

import project.data.games.IGameLogic;
import project.data.games.WinState;

import java.util.ArrayList;


public class TicTacToeGameLogic implements IGameLogic {

    private String rulesPath;
    private TicTacToeBoard board;


    public TicTacToeGameLogic() {
        this.board = new TicTacToeBoard();
    }

    /**
     * This method checks for win for all the games.
     *
     * @return true if the game results a win for any of the player, else returns false.
     */
    public boolean checkGameEnd() {
        return false;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * Check the current state of the game.
     *
     * @return WIN/LOSS/TIE/NONE for the player based on game state.
     */
    @Override
    public WinState getGameEndState() {
        return null;
    }

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     */
    public void updateBoard(TicTacToeMoveInfo move) {
        // if (Board.placePiece()):
        //      if (Board.isWon):
        //          swap(indice 1, indece 2)
        //
    }

    /**
     * This method is used to check if a move is valid.
      * @param pos is the position to check for the valid move.
     * @param board is the board that the position is checked on.
     * @return true if it is a valid move, else return false.
     */
    public boolean isValidMove(Position pos, TicTacToeMiniBoard board){
        return false;
    }

    /**
     * Update timer, etc. that we might add
     */
    public void playTurn(){
        //TODO EDIT COMMENT when decided what we are going to do
    }


    /**
     * Gets a random mini board after a mini board is won to swap with.
     * Uses getRandMiniIndex to get a value between 0-8, checks it is not the index of the board we are swapping with.
     *
     * @param pos Position of a pre-selected mini board that is to be swapped with.
     * @return Position of the randomly selected mini board.
     */
    public Position getRandMiniPosition(Position pos) {
        return Position.TOP;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * Gets random integer in the range of 0-8.
     *
     * @return Position corresponding to a random integer from 0-8.
     */
    private int getRandMiniIndex() {
        return 0;

        //TODO CODE IMPLEMENTATION
    }



    public TicTacToeBoard getBoard() {
        return this.board;
    }

}
