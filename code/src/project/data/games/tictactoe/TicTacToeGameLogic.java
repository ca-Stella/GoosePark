package project.data.games.tictactoe;

/**
 * This method is the main functionality of tic-tac-toe game.
 */

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.net.Observer;

public class TicTacToeGameLogic implements IGameLogic, Observer {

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
    public boolean checkWin() {
        return false;

        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method checks for draws for tictactoe.
     *
     * @return true if the game results in a draw between both the players, else returns false.
     */
    @Override
    public boolean checkDraw() {
        return false;

        //TODO CODE IMPLEMENTATION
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

    //@Overide
    public void update(String input){

    }
}
