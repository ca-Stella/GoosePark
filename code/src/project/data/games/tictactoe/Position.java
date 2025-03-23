package project.data.games.tictactoe;

/**
 * This enum is used for all the positions in a tic-tac-toe board.
 */

public enum Position {
    TOPLEFT(0, 0), TOP(0, 1), TOPRIGHT(0, 2),
    MIDLEFT(1, 0), MID(1, 1), MIDRIGHT(1, 2),
    BOTLEFT(2, 0), BOT(2, 1), BOTRIGHT(2,2);

    /**
     * Row index of the position
     */
    private final int row;

    /**
     * Column index of the position
     */
    private final int col;

    Position(int row, int col) {
        this.row = row;
        this.col = col;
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
}
