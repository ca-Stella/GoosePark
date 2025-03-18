package chess;


import java.util.ArrayList;

public class King extends Piece {

    public King(boolean white, int x, int y) {
        super(PieceType.KING, white, x, y);
    }
    ChessGameLogic chessGameLogic = new ChessGameLogic();

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        if (!piece.hasMoved()){
        }
        return validMoves;
    }
}
