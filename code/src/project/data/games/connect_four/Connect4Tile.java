package project.data.games.connect_four;

import javafx.scene.control.Button;

public class Connect4Tile {
    protected Button button;
    private ChipType chip;

    public Connect4Tile(){
        this.button = new Button();
        this.chip = null;
    }

    public void updateBoard(ChipType chip){
        this.chip = chip;
    }

    public ChipType getChip() {
        return chip;
    }

    public boolean isEmpty(){
        return chip == null;
    }

}
