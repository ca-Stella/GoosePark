package project.data.games;

import javafx.scene.layout.GridPane;

/**
 * This is the abstract class for Board and this is going to be used for all the games.
 * Each game will make a unique board by extending this and executing their own unique board styles.
 */

public abstract class AbstractBoard {

    protected int BOARD_SIZE;
    private GridPane grid;

    //TODO is this it for AbstractBoard? I added getters and setters because the attributes are private.
    // but there should be more to it.

    public int getBOARD_SIZE() {
        return BOARD_SIZE;
    }

    public void setBOARD_SIZE(int BOARD_SIZE) {
        this.BOARD_SIZE = BOARD_SIZE;
    }

    public GridPane getGrid() {
        return grid;
    }

    public void setGrid(GridPane grid) {
        this.grid = grid;
    }
}