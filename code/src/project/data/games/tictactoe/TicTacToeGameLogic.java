package project.data.games.tictactoe;

/**
 * This method is the main functionality of tic-tac-toe game.
 */

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;


public class TicTacToeGameLogic implements IGameLogic {

    private String rulesPath;
    private boolean ourTurn;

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
        //TODO CODE IMPLEMENTATION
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

    @Override
    public void receiveMove(AbstractBoard board) {

    }


             /*
        O O O
        X X X
        _ _ _
      */
}
