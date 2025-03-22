package project.data.games;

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

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
