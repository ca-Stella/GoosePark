package project.data.games.tictactoe;

/**
 * This class is going to serve the purpose of a tile on tic-tac-toe board.
 */

public class TicTacToeTile {

    protected boolean taken;

    protected PieceType taker;

    public boolean isTaken() {
        return taken;
    }

    public void setTaken(boolean taken) {
        this.taken = taken;
    }

    public PieceType getTaker() {
        return taker;
    }

    public void setTaker(PieceType taker) {
        this.taker = taker;
    }
}
