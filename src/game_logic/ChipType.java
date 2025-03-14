package game_logic;

/**
 * This is the enumeration for Chip Type for the connect4 game.
 */

public enum ChipType {

    RED(0),         //sets the value for RED as 0 so RED can be used instead of 0.
    BLUE(1);        //sets the value for BLUE as 1 so BLUE can be used instead of 1.

    ChipType(final Integer value) {}
}
