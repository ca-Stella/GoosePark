package project.data.games.tictactoe;

import javafx.scene.control.Button;
import project.data.profile.User;


/**
 * This class is going to serve the purpose of a tile on tic-tac-toe board.
 */

public class TicTacToeTile {

    protected TicTacToeMiniBoard parent;
    private User owner;
    protected Button button;

    public TicTacToeTile(Button button, TicTacToeMiniBoard parent) {
        this.parent = parent;
        this.owner = null;
    }

    protected void onClick(){
        //TODO CODE IMPLEMENTATION
        //I have no idea what to write because the method name isn't helping ;-;
        //This will be done when
    }

    public User getOwner(){
        return this.owner;
    }

    private void updateBoard() {
        //TODO CODE IMPLEMENTATION
        //I don't know how we are going to execute this so mb gang.
    }
}
