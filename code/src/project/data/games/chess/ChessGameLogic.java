package project.data.games.chess;

import java.util.ArrayList;

public class ChessGameLogic {
    //write java doc
    //main function to help us test
    /**
     * This method checks for Check
     * int 1 is white king in check
     * int 2 is black king in check
     * int 3 is both kings in check
     * int 0 is no king in check
     * @param board
     * @return int[]
     */
    public int checkForCheck(ChessBoard board, Piece piece, int x, int y){
        //then call checks
        int oldX = piece.getX();
        int oldY = piece.getY();
        Piece potentialCapturedPiece = board.getBoard().get(x).get(y).getPiece();
        board.movePiece(x, y, piece);

        int checkStatus = 0;

        if(piece.isWhite()){
            for(Piece blackPiece : board.blackPieces){
                for(ChessTile validMove : blackPiece.showValidMoves(board, blackPiece)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()){
                        checkStatus = 1;
                    }
                }
            }

            board.flipBoard();

            for(Piece whitePiece : board.whitePieces){
                for(ChessTile validMove : whitePiece.showValidMoves(board, whitePiece)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()){
                        if(checkStatus == 1){
                            checkStatus = 3;
                        }
                        else{
                            checkStatus = 2;
                        }
                    }
                }
            }
        }else{
            for(Piece whitePiece : board.whitePieces){
                for(ChessTile validMove : whitePiece.showValidMoves(board, whitePiece)){
                    System.out.printf("We are checking the attacking piece moves: %d %d\n", validMove.getXtile(), validMove.getYtile());
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()){
                        checkStatus = 2;
                    }
                }
            }

            board.flipBoard();

            for(Piece blackPiece : board.blackPieces){
                for(ChessTile validMove : blackPiece.showValidMoves(board, blackPiece)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()){
                        if(checkStatus == 2){
                            checkStatus = 3;
                        }
                        else{
                            checkStatus = 1;
                        }
                    }
                }
            }
        }

        board.movePiece(oldX, oldY, piece);
        board.getBoard().get(x).get(y).setPiece(potentialCapturedPiece);
        board.flipBoard();
        return checkStatus;
    }
    public boolean checkForCheckmate(ChessBoard board, ArrayList<Piece> activePieces){
        Piece king = null;
        for (Piece piece : activePieces) {
            if (piece.getType() == PieceType.KING) {
                king = piece;
                break;
            }
        }

        for ( Piece piece : activePieces){
            ArrayList<ChessTile> validMoves = piece.showValidMoves(board, piece);
            for(ChessTile validMove : validMoves){
                int checkStatus1 = checkForCheck(board, piece, validMove.getXtile(), validMove.getYtile());
                if (king.isWhite()) {
                    if (checkStatus1 == 0 || checkStatus1 == 2) {
                        return false;
                    }
                } else {
                    if (checkStatus1 == 0 || checkStatus1 == 2) {
                        return false;
                    }
                }
            }
        }

        System.out.println("King is in Checkmate");
        return true;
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
