package project.data.games.tictactoe;

/**
 * TicTAcToeTile
 *
 * This class represents the tile on the tic-tac-toe board.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeTile {

    private boolean taken = false;

    private PieceType taker = null;

    public boolean isTaken() {
        return taken;
    }

    public PieceType getTaker() {
        return taker;
    }

    public void clear() {
        taken = false;
        taker = null;
    }

    protected void setTaker(PieceType taker) {
        this.taken = true;
        this.taker = taker;
    }
}
