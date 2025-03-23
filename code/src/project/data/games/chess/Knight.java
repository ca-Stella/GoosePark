package project.data.games.chess;

public class Knight extends Piece{
    public Knight(boolean white, int x, int y) {
        super(PieceType.KNIGHT, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
