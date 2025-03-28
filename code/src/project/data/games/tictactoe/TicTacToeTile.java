package project.data.games.tictactoe;

/**
 * TicTAcToeTile
 *
 * This class represents the tile on the tic-tac-toe board.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeTile {

    private boolean taken;

    private PieceType taker;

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
