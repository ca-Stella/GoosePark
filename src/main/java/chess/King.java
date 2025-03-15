package chess;


import java.util.ArrayList;

public class King extends Piece {

    public King(boolean white, int x, int y) {
        super(PieceType.KING, white, x, y);
    }


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        return null;
    }
}
