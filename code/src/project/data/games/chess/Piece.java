package project.data.games.chess;

public abstract class Piece {
    private final PieceType type;
    private final boolean white;
    private int x;
    private int y;

    public Piece(PieceType type, boolean white, int x, int y) {
        this.type = type;
        this.white = white;
        this.x = x;
        this.y = y;
    }

    public abstract int[] ShowValidMoves(ChessBoard board);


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
    public void move(int targetX, int targetY) {

    }
}
