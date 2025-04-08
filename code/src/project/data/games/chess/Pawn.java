package project.data.games.chess;

import java.util.ArrayList;

/**
 * The Pawn class represents a pawn piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a pawn.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class Pawn extends Piece {

    /**
     * Constructs a Pawn piece with the specified color and position.
     *
     * @param white true if the pawn is white, false if black
     * @param x the x-coordinate of the pawn's position
     * @param y the y-coordinate of the pawn's position
     */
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


    /**
     * Returns a list of valid moves for a pawn piece.
     *
     * @param board the chess board
     * @param piece the pawn piece
     * @param chessGameLogic the chess game logic
     * @return a list of valid moves for the pawn piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic chessGameLogic) {
        //logic for pawn movement
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        if (!piece.hasMoved()) { // if the pawn has not moved yet you have 2 options forward
            if (chessGameLogic.isValidMove(x - 1, y, piece, board) && board.getBoard().get(x - 1).get(y).getPiece() == null) {
                validMoves.add(board.getBoard().get(x - 1).get(y));
                if (chessGameLogic.isValidMove(x - 2, y, piece, board) && board.getBoard().get(x - 2).get(y).getPiece() == null) {
                    validMoves.add(board.getBoard().get(x - 2).get(y));
                    //set en passant
//                    this.enPassant = true;
                }
            }
        } else { // else just the one forward
            if (chessGameLogic.isValidMove(x - 1, y, piece, board) && board.getBoard().get(x - 1).get(y).getPiece() == null) {
                validMoves.add(board.getBoard().get(x - 1).get(y));
            }
        }
        if (chessGameLogic.isValidMove(x - 1, y - 1, piece, board) && board.getBoard().get(x - 1).get(y - 1).getPiece() != null) { // check for capture in diagonal pieces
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
//        if (chessGameLogic.isValidMove(x, y - 1, piece, board)) {
//            if (board.getBoard().get(x).get(y - 1).getPiece() != null && board.getBoard().get(x).get(y - 1).getPiece().getType() == PieceType.PAWN && board.getBoard().get(x).get(y - 1).getPiece().isWhite() != piece.isWhite()) {
//                //set this piece to a pawn to check for en passant
//                Piece pawn = board.getBoard().get(x).get(y - 1).getPiece();
//                if (((Pawn) pawn).getEnPassant()) {
//                    //check if the tile is open
//                    if (chessGameLogic.isValidMove(x - 1, y - 1, piece, board) && board.lastMovedPiece != null && board.lastMovedPiece.getX() == x && board.lastMovedPiece.getY() == y-1) {
//                        validMoves.add(board.getBoard().get(x - 1).get(y - 1));
//
//                    }
//                }
//            }
//        }
//        if (chessGameLogic.isValidMove(x, y + 1, piece, board)) {
//            if (board.getBoard().get(x).get(y + 1).getPiece() != null && board.getBoard().get(x).get(y + 1).getPiece().getType() == PieceType.PAWN && board.getBoard().get(x).get(y + 1).getPiece().isWhite() != piece.isWhite()) {
//                //set this piece to a pawn to check for en passant
//                Piece pawn = board.getBoard().get(x).get(y + 1).getPiece();
//                if (((Pawn) pawn).getEnPassant() && board.lastMovedPiece != null && board.lastMovedPiece.getX() == x && board.lastMovedPiece.getY() == y+1) {
//                    //check if the tile is open
//                    if (chessGameLogic.isValidMove(x - 1, y + 1, piece, board)) {
//                        validMoves.add(board.getBoard().get(x - 1).get(y + 1));
//                    }
//                }
//            }
        return validMoves;
    }
}
