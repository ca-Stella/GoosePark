package chess;

import java.util.ArrayList;
import chess.ChessGameLogic;
import chess.ChessBoard;

public class Pawn extends Piece{
    public Pawn(boolean white, int x, int y) {
        super(PieceType.PAWN, white, x, y);
    }
    ChessGameLogic chessGameLogic = new ChessGameLogic();

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        //logic for pawn movement
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        if(!piece.hasMoved()){
            System.out.println("Pawn has not moved");
            if(board.getBoard().get(x - 1).get(y).getPiece() == null){
                validMoves.add(board.getBoard().get(x - 1).get(y));
                if(board.getBoard().get(x - 2).get(y).getPiece() == null){
                    validMoves.add(board.getBoard().get(x - 2).get(y));
                }
            }
        }else {
            if(board.getBoard().get(x - 1).get(y).getPiece() == null){
                validMoves.add(board.getBoard().get(x - 1).get(y));
            }
        }
        if(chessGameLogic.isValidMove(x-1, y-1, piece, board) && board.getBoard().get(x - 1).get(y - 1).getPiece() != null){
            if(chessGameLogic.checkForCapture(x-1, y-1, piece, board)){
                validMoves.add(board.getBoard().get(x - 1).get(y - 1));
            }
        }
        if(chessGameLogic.isValidMove(x-1, y+1, piece, board) && board.getBoard().get(x - 1).get(y + 1).getPiece() != null){
            if(chessGameLogic.checkForCapture(x-1, y+1, piece, board)){
                validMoves.add(board.getBoard().get(x - 1).get(y + 1));
            }
        }
        return validMoves;
    }
}
