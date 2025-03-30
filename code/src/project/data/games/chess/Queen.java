package project.data.games.chess;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece{


    public Queen(boolean white, int x, int y) {
        super(PieceType.QUEEN, white, x, y);
    }
    private static final int[][] QUEEN_DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}, {-1, 1}, {1,-1}, {-1,-1}, {1,1}};
    ChessGameLogic chessGamelogic = new ChessGameLogic();


    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        for (int [] direction : QUEEN_DIRECTIONS){
            int newX = x + direction[0];
            int newY = y + direction[1];
            while (chessGamelogic.isValidMove(newX, newY, piece, board)){
                if (board.getBoard().get(newX).get(newY).getPiece() != null && !chessGamelogic.checkForCapture(newX, newY, piece, board)){
                    break;
                }
                else if(board.getBoard().get(newX).get(newY).getPiece() != null && chessGamelogic.checkForCapture(newX, newY, piece, board)){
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
