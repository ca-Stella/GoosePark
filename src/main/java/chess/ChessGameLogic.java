package chess;

import java.util.ArrayList;

public class ChessGameLogic {
    public boolean checkForCheck(ChessBoard board){
        // add way to always know where the king is, easier than having to loop through the board to find them
        // loop through the board and on all opponent pieces call show valid moves, if the king's pos is in any,\
        for(int i = 0; i < board.getBoard().size(); i++){
            for(int j = 0; j < board.getBoard().size(); j++){
                if(board.getBoard().get(i).get(j).getPiece() != null){
                    ArrayList<ChessTile> validMoves = board.getBoard().get(i).get(j).getPiece().showValidMoves(board, board.getBoard().get(i).get(j).getPiece());
                    for(ChessTile tile : validMoves){
                        if(tile.getPiece() != null && tile.getPiece().getType() == PieceType.KING && tile.getPiece().isWhite() != board.getBoard().get(i).get(j).getPiece().isWhite()){
                            return true;
                        }
                    }
                }
            }
        }
        // the king is then in check.
        // to check for a valid move for the king we must see if the king has any legal moves to get out of check,
        // this means checking all valid moves for the king and seeing if any are not in any of the valid moves of opponent pieces
        // then we must also check our own pieces to see if we are able to block, or capture the piece placing us in check
        // to do this we will call show valid moves on our pieces, do a "test move" where we move the piece,
        // check if the king is still in check, if he is we revert the move and discard it as a potential move,
        // if he is not we keep it as a valid move to get out of check.
        // we also need to call checkForCheck before we move any of our own pieces to ensure we are not putting our self in check
        // how we want to store all the opponents valid moves I am unsure of. We could store them so we can check them against the king's moves
        // and then check them against our own pieces moves, or we can just re-loop through the board every time and when there is an overlap
        // meaning one of our pieces show valid moves overlaps with one of the opponents show valid moves,
        // we do a "test move" and check if we are still in check after that.
        // biggest roadblock for checkForCheck and CheckForCheckmate will be checking our own moves,
        // to check for capturing the piece/pieces placing us in check or any block we can perform.

        // This is a rough layout of what we have to do and what we have to figure out on how we want to implement it,
        // hopefully this will help you if you decide to start coding the logic for win conditions!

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
            valid = true;
        }

        return valid;
    }
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return board.getBoard().get(x).get(y).getPiece().isWhite() != piece.isWhite();
    }
}
