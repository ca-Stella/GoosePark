package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;


    /***
     * Purpose: Updates UI with visual indication of invalid move.
     */
    @Override
    public void showInvalidMove() {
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

    /**
     * This method checks for win for all the games.
     *
     * @return true if the game results a win for any of the player, else returns false.
     */
    @Override
    public boolean checkGameEnd() {
        return false;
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

    /*
    /**
     *   Purpose: Updates board after a move has been made aka render
     *
     */


    @Override
    public void updateBoard() {
    }

    /**
     *   Purpose: Updates board from an incoming board from the server.
     *
     */
    @Override
    public void receiveMove(AbstractBoard board) {

    }
}
