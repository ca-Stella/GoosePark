package project.data.games.chess;

import java.util.ArrayList;


public class Pawn extends Piece {
    public Pawn(boolean white, int x, int y) {
        super(PieceType.PAWN, white, x, y);
    }


    private boolean enPassant = false;

    //getter
    public boolean getEnPassant() {
        return enPassant;
    }

    public void setEnPassant(boolean enPassant) {
        this.enPassant = enPassant;
    }

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic chessGameLogic) {
        //logic for pawn movement
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        if (!piece.hasMoved()) {
            if (board.getBoard().get(x - 1).get(y).getPiece() == null) {
                validMoves.add(board.getBoard().get(x - 1).get(y));
                if (chessGameLogic.isValidMove(x-2, y, piece, board) && board.getBoard().get(x - 2).get(y).getPiece() == null) {
                    validMoves.add(board.getBoard().get(x - 2).get(y));
                    //set en passant
//                    this.enPassant = true;
                }
            }
        } else {
            if (board.getBoard().get(x - 1).get(y).getPiece() == null) {
                validMoves.add(board.getBoard().get(x - 1).get(y));
            }
        }
        if (chessGameLogic.isValidMove(x - 1, y - 1, piece, board) && board.getBoard().get(x - 1).get(y - 1).getPiece() != null) {
            if (chessGameLogic.checkForCapture(x - 1, y - 1, piece, board)) {
                validMoves.add(board.getBoard().get(x - 1).get(y - 1));
            }
        }
        if (chessGameLogic.isValidMove(x - 1, y + 1, piece, board) && board.getBoard().get(x - 1).get(y + 1).getPiece() != null) {
            if (chessGameLogic.checkForCapture(x - 1, y + 1, piece, board)) {
                validMoves.add(board.getBoard().get(x - 1).get(y + 1));
            }
        }
        //en passant
        if (chessGameLogic.isValidMove(x, y - 1, piece, board)) {
            if (board.getBoard().get(x).get(y - 1).getPiece() != null && board.getBoard().get(x).get(y - 1).getPiece().getType() == PieceType.PAWN && board.getBoard().get(x).get(y - 1).getPiece().isWhite() != piece.isWhite()) {
                //set this piece to a pawn to check for en passant
                Piece pawn = board.getBoard().get(x).get(y - 1).getPiece();
                if (((Pawn) pawn).getEnPassant()) {
                    //check if the tile is open
                    if (chessGameLogic.isValidMove(x - 1, y - 1, piece, board) && board.lastMovedPiece != null && board.lastMovedPiece.getX() == x && board.lastMovedPiece.getY() == y-1) {
                        validMoves.add(board.getBoard().get(x - 1).get(y - 1));

                    }
                }
            }
        }
        if (chessGameLogic.isValidMove(x, y + 1, piece, board)) {
            if (board.getBoard().get(x).get(y + 1).getPiece() != null && board.getBoard().get(x).get(y + 1).getPiece().getType() == PieceType.PAWN && board.getBoard().get(x).get(y + 1).getPiece().isWhite() != piece.isWhite()) {
                //set this piece to a pawn to check for en passant
                Piece pawn = board.getBoard().get(x).get(y + 1).getPiece();
                if (((Pawn) pawn).getEnPassant() && board.lastMovedPiece != null && board.lastMovedPiece.getX() == x && board.lastMovedPiece.getY() == y+1) {
                    //check if the tile is open
                    if (chessGameLogic.isValidMove(x - 1, y + 1, piece, board)) {
                        validMoves.add(board.getBoard().get(x - 1).get(y + 1));
                    }
                }
            }

        }
        return validMoves;
    }
}
