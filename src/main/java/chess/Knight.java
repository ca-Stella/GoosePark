package chess;

public class Knight extends Piece{
    public Knight(boolean white, int x, int y) {
        super(PieceType.KNIGHT, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board, Piece piece) {
        return new int[0];
    }
}
