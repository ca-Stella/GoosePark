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

    @Override
    public void updateBoard() {
    }

    @Override
    public void receiveMove(AbstractBoard board) {
        //
    }
}
