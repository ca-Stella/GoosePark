package chess;

import java.util.ArrayList;

public class Queen extends Piece{


    public Queen(boolean white, int x, int y) {
        super(PieceType.QUEEN, white, x, y);
    }


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        return null;
    }
}
