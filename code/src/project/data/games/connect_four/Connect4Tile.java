package project.data.games.connect_four;

import javafx.scene.control.Button;

public class Connect4Tile {
    protected Button button;
    private ChipType chip;

    public Connect4Tile(){
        this.button = new Button();
        this.chip = null;
    }

    /**
     *  Updates the board, render for player.
     * @param chip takes a chip color to update board with the respective chip.
     */
    public void updateBoard(ChipType chip){
        this.chip = chip;
    }

    /***
     * Return chip in a tile.
     * @return chip
     */
    public ChipType getChip() {
        return chip;
    }

    /***
     * Check for empty tile
     * @return confirmation T/F if empty
     */
    public boolean isEmpty(){
        return chip == null;
    }

}
