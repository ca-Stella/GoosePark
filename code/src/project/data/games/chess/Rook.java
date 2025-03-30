package project.data.games.chess;

import java.util.ArrayList;

public class Rook extends Piece{

    public Rook (boolean white, int x, int y) {
        super(PieceType.ROOK, white, x, y);
    }
    ChessGameLogic chessGameLogic = new ChessGameLogic();
    private static final int[][] ROOK_DIRECTIONS = new int[][]{
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        for (int[] direction : ROOK_DIRECTIONS) {
            int newX = x + direction[0];
            int newY = y + direction[1];
            while (chessGameLogic.isValidMove(newX, newY, piece, board)){
                if (board.getBoard().get(newX).get(newY).getPiece() != null && !chessGameLogic.checkForCapture(newX, newY, piece, board)){
                    break;
                }
                else if(board.getBoard().get(newX).get(newY).getPiece() != null && chessGameLogic.checkForCapture(newX, newY, piece, board)){
                    validMoves.add(board.getBoard().get(newX).get(newY));
                    break;
                }
                else{
                    validMoves.add(board.getBoard().get(newX).get(newY));
                }
                newX = newX + direction[0];
                newY = newY + direction[1];
            }
        }
        return validMoves;
    }
}
