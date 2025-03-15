package chess;

public class Bishop extends Piece{

    public Bishop (boolean white, int x, int y) {
        super(PieceType.BISHOP, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board, Piece piece) {
        return new int[0];
    }
}
