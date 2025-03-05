package chess;

public class Piece {
    private final PieceType type;
    private final boolean white;

    public Piece(PieceType type, boolean white) {
        this.type = type;
        this.white = white;
    }

    public PieceType getType() {
        return type;
    }

    public boolean isWhite() {
        return white;
    }
}
