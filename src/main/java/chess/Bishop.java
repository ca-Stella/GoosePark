package chess;

import java.util.ArrayList;

public class Bishop extends Piece{

    public Bishop (boolean white, int x, int y) {
        super(PieceType.BISHOP, white, x, y);
    }
    ChessGameLogic chessGameLogic = new ChessGameLogic();

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        return null;
    }
}
