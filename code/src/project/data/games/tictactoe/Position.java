package project.data.games.tictactoe;

import javafx.geometry.Pos;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Position
 *
 * This enum holds the positions of different indices on a 3x3 tic-tac-toe board.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public enum Position implements Serializable {
    TOPLEFT(0, 0, 0, "top left"), TOP(1, 0, 1, "top middle"), TOPRIGHT(2, 0, 2, "top right"),
    MIDLEFT(3, 1, 0, "middle left"), MID(4, 1, 1, "middle middle"), MIDRIGHT(5, 1, 2, "middle right"),
    BOTLEFT(6, 2, 0, "bottom left"), BOT(7, 2, 1, "bottom middle"), BOTRIGHT(8, 2,2, "bottom right");

    /**
     * Index of the position, 0-8.
     */
    private final int ind;
    /**
     * Row index of the position
     */
    private final int row;

    /**
     * Column index of the position
     */
    private final int col;

    /**
     * String version of the position
     */
    private final String str;

    Position(int ind, int row, int col, String string) {
        this.ind = ind;
        this.row = row;
        this.col = col;
        this.str = string;
    }

    /**
     * Gets the index of a position.
     * @return the index of the position.
     */
    public int getInd() {
        return ind;
    }

    /**
     * This method is used to get the row of a position.
     * @return the row of the position.
     */
    public int getRow() {
        return row;
    }

    /**
     * This method is used to get the column of a position.
     * @return the column of the position.
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns a position given its index.
     * @param ind The index of the position.
     * @return The position of the index.
     */
    public static Position indToPos(int ind) {
        return switch (ind){
            case 0 -> TOPLEFT;
            case 1 -> TOP;
            case 2 -> TOPRIGHT;
            case 3 -> MIDLEFT;
            case 4 -> MID;
            case 5 -> MIDRIGHT;
            case 6 -> BOTLEFT;
            case 7 -> BOT;
            case 8 -> BOTRIGHT;
            default -> null;
        };
    }

    @Override
    public String toString() {
        return this.str;
    }
}
