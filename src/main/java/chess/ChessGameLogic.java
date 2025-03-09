package chess;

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
        if(board.getBoard().get(x).get(y).getPiece() != null && board.getBoard().get(x).get(y).getPiece().isWhite() != piece.isWhite()){
            valid = true;
        }
        else{
            valid = false;
        }

        return valid;
    }
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return false;
    }
}
