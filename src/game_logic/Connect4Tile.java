package game_logic;

import javafx.scene.control.Button;

/**
 * This class serves the purpose of a tile on the Connect4Board.
 */

public class Connect4Tile {

    protected final String message = "I am limited by the technology of my time, but one day you will figure this out...";
    protected Button button;
    private ChipType chip;

    /**
     * This method is used to update the board on the player's client (and maybe the opponent's client)
     */

    private void updateBoard(){
        //TODO CODE IMPLEMENTATION

    }

    /**
     * This method is used to get the chip on the specific tile.
     * @return the chip on the specific tile.
     */

    protected ChipType getChip(){       //changes this to protected because private doesn't allow it to be used in Board
        return this.chip;
    }

}
