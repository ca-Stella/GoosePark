package chess;

import java.util.ArrayList;

public class Pawn extends Piece{
    public Pawn(boolean white, int x, int y) {
        super(PieceType.PAWN, white, x, y);
    }

    @Override
    public int[] ShowValidMoves(ChessBoard board, Piece piece) {

        int x = piece.getX();
        int y = piece.getY();



        return new int[0];
    }

}
