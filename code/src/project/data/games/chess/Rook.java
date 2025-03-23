package project.data.games.chess;

public class Rook extends Piece{

    public Rook (boolean white, int x, int y) {
        super(PieceType.ROOK, white, x, y);
    }


    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
