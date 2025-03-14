package game_logic;

import javafx.scene.layout.GridPane;

public abstract class AbstractBoard {

    private int BOARD_SIZE;
    private GridPane grid;

    //TODO is this it for todo? I added getters and setters because they are private but there should be more to it.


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