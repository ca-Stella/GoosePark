package project.data.games.chess;



public class King extends Piece {

    public King(boolean white, int x, int y) {
        super(PieceType.KING, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board) {
        return new int[0];
    }
}
