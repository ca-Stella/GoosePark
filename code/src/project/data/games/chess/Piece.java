package project.data.games.chess;

import java.util.ArrayList;

public abstract class Piece {
    private final PieceType type;
    private final boolean white;
    private int x;
    private int y;
    private boolean hasMoved;

    public Piece(PieceType type, boolean white, int x, int y) {
        this.type = type;
        this.white = white;
        this.x = x;
        this.y = y;
        this.hasMoved = false;
    }

    public abstract ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic);


    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public PieceType getType() {
        return type;
    }

    public boolean isWhite() {
        return white;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }
}
