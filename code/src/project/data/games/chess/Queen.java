package project.data.games.chess;

public class Queen extends Piece{


    public Queen(boolean white, int x, int y) {
        super(PieceType.QUEEN, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
