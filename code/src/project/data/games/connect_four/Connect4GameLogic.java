package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;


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

    @Override
    public void updateBoard() {

    }

    @Override
    public void receiveMove(AbstractBoard board) {

    }
}
