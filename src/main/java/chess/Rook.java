package chess;

import java.util.ArrayList;

public class Rook extends Piece{

    public Rook (boolean white, int x, int y) {
        super(PieceType.ROOK, white, x, y);
    }


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        return null;
    }
}
