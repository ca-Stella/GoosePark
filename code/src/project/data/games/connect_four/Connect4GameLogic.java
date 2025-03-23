package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;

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

    @Override
    public boolean checkWin() {
        return false;
    }

    @Override
    public boolean checkDraw() {
        return false;
    }
    /**
     *   Purpose: Updates board after a move has been made aka render
     */


    @Override
    public void updateBoard() {
    }

    /**
     *   Purpose: Updates board from an incoming board from the server.
     */
    @Override
    public void receiveMove(AbstractBoard board) {

    }
}
