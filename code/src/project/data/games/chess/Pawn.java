package project.data.games.chess;

public class Pawn extends Piece{
    public Pawn(boolean white, int x, int y) {
        super(PieceType.PAWN, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
