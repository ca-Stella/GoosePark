package chess;

import java.util.ArrayList;

public class Knight extends Piece{
    public Knight(boolean white, int x, int y) {
        super(PieceType.KNIGHT, white, x, y);
    }


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        return null;
    }
}
