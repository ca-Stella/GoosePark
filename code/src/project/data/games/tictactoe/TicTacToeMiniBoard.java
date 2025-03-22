package project.data.games.tictactoe;

import javafx.scene.layout.GridPane;
import project.app.games.WinState;
import project.data.games.AbstractBoard;
import project.data.profile.User;

import java.util.ArrayList;

public class TicTacToeMiniBoard extends AbstractBoard {

    private TicTacToeBoard parent;
    private ArrayList<TicTacToeTile> miniboard;      //it says Array in the diagram but that don't work for this
    private boolean isFull = false;
    private WinState winstate = WinState.NONE;
    private User winner = null;


    public TicTacToeMiniBoard(TicTacToeBoard parent) {
//        this.setGrid(new GridPane());
        this.parent = parent;
    }

    protected boolean isValidMove(){
        return true;
    }

    protected ArrayList<TicTacToeTile> getEmptyIndices() {
        return new ArrayList<>();
    }

    public User getWinner() {
        return winner;
    }

    public boolean isWon() {
        return false;
    }

}
