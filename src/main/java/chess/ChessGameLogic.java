package chess;

import java.util.ArrayList;

public class ChessGameLogic {
    public boolean checkForCheck(){
        return false;
    }
    public boolean checkForCheckmate(){
        return false;
    }
    public boolean checkForForcedStalemate(){
        return false;
    }
    public boolean gambleSuccess(){
        return false;
    }


    public boolean isValidMove(int x, int y, Piece piece, ChessBoard board){
        boolean valid;
        if(x >= board.getBoard().size() || y >= board.getBoard().size() || x < 0 || y < 0){
            valid = false;
        }
        else if(board.getBoard().get(x).get(y).getPiece() != null && board.getBoard().get(x).get(y).getPiece().isWhite() == piece.isWhite()){

            valid = false;
        }
        else{
            valid = false;
        }

        return valid;
    }
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return board.getBoard().get(x).get(y).getPiece().isWhite() != piece.isWhite();
    }
}
