package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;



    public Connect4GameLogic(Connect4Board board, String rulesPath){
        this.board = board;
        this.rulesPath = rulesPath;
    }
    /***
     * Purpose: Updates UI with visual indication of invalid move.
     */
    @Override
    public void showInvalidMove() {
        //TODO: enable invalid move ui in controller.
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
     *   Purpose: Updates board after a move has been made.
     */
    @Override
    public void updateBoard() {
    }

    /**
     *   Purpose: Updates board from an incoming board from the server.
     */
    @Override
    public void receiveMove(AbstractBoard board) {
            this.board = (Connect4Board) board;
    }

    public Connect4Board getBoard(){

        return this.board;
    }
}
