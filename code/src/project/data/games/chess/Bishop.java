package project.data.games.chess;

public class Bishop extends Piece{

    public Bishop (boolean white, int x, int y) {
        super(PieceType.BISHOP, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
