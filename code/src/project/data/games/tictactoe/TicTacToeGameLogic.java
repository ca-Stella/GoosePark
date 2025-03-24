package project.data.games.tictactoe;

/**
 * This method is the main functionality of tic-tac-toe game.
 */

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;
import project.net.Observer;

import java.util.ArrayList;

public class TicTacToeGameLogic implements IGameLogic, Observer {
    private String rulesPath;
    private boolean ourTurn;

    /**
     * This method sees if the move made by a player is invalid or not.
     *
     * @return true if the move valid, else returns false.
     */
    @Override
    public void showInvalidMove() {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method checks for win for all the games.
     *
     * @return true if the game results a win for any of the player, else returns false.
     */
    @Override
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
     * This method is responsible for receiving the moves of the opponent.
     *
     * @param input is the board after a move has been by the opponent.
     *              This is useful as making a move doesn't necessarily mean they ended their turn
     *              as they could use a "power-up" to manipulate the board in some way too. Just something
     *              we might execute.
     */
    //@Overide
    public void update(String input){

    }

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     */
    @Override
    public void updateBoard() {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is responsible for receiving the moves of the opponent.
     *
     * @param board is the board after a move has been by the opponent.
     *              This is useful as making a move doesn't necessarily mean they ended their turn
     *              as they could use a "power-up" to manipulate the board in some way too. Just something
     *              we might execute.
     */
    @Override
    public void receiveMove(AbstractBoard board) {
        //TODO CODE IMPLEMENTATION
    }


    /**
     * Update timer, etc. that we might add
     */
    public void playTurn(){
        //TODO EDIT COMMENT when decided what we are going to do
    }

    /**
     * Create string version of the board
     */
    @Override
    public String toString() {
        return "";
    }

    /**
     * Create board from string
     */
    @Override
    public AbstractBoard toBoard() {
        return null;
    }

    /**
     * Send the current board (in string) to network.
     *
     * @param string String representation of the board
     * @return true if successful; false otherwise
     */
    @Override
    public boolean sendToNet(String string) {
        return false;
    }

    @Override
    public void update(Object object) {

    }
}
