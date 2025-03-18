package chess;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    public Knight(boolean white, int x, int y) {
        super(PieceType.KNIGHT, white, x, y);
    }

    ChessGameLogic chessGameLogic = new ChessGameLogic();
    private static final int[][] KNIGHT_OFFSETS = {
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        List<int[]> potentialMoves = potentialKnightMoves(piece);
        for (int[] move : potentialMoves) {
            int targetX = move[0];
            int targetY = move[1];
            if (chessGameLogic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() == null) {
                System.out.println("added!");
                validMoves.add(board.getBoard().get(targetX).get(targetY));
            }
            else if (chessGameLogic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() != null) {
                if (chessGameLogic.checkForCapture(targetX, targetY, piece, board)){
                    System.out.println("found!");
                    validMoves.add(board.getBoard().get(targetX).get(targetY));
                }
            }
        }

        return validMoves;
    }

    private List<int[]> potentialKnightMoves(Piece piece) {
        int x = piece.getX();
        int y = piece.getY();

        List<int[]> moves = new ArrayList<>();
        for (int[] offset : KNIGHT_OFFSETS) {
            int newX = x + offset[0];
            int newY = y + offset[1];
            moves.add(new int[] { newX, newY });
            System.out.println(newX + " " + newY);
        }

        return moves;
    }
}
