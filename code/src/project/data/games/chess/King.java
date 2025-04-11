package project.data.games.chess;


import java.util.ArrayList;
import java.util.List;

/**
 * The King class represents a king piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a king.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class King extends Piece {

    /**
     * Constructs a King piece with the specified color and position.
     *
     * @param white true if the king is white, false if black
     * @param x the x-coordinate of the king's position
     * @param y the y-coordinate of the king's position
     */
    public King(boolean white, int x, int y) {
        super(PieceType.KING, white, x, y);
    }

    // Offsets for the king's potential moves
    private static final int[][] KING_OFFSETS = {
            {1, 0}, {1, 1}, {0, 1}, {-1, 1},
            {-1, 0}, {-1, -1}, {0, -1}, {1, -1}
    };

    /**
     * Returns a list of valid moves for a king piece.
     *
     * @param board the chess board
     * @param piece the king piece
     * @param logic the chess game logic
     * @return a list of valid moves for the king piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        List<int[]> potentialMoves = potentialKingMoves(piece);
        for(int[] move : potentialMoves){ // for each potential move check if its valid
            int targetX = move[0];
            int targetY = move[1];
            if(logic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() == null){
                validMoves.add(board.getBoard().get(targetX).get(targetY));
            }
            else if(logic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() != null){
                if(logic.checkForCapture(targetX, targetY, piece, board)){
                    validMoves.add(board.getBoard().get(targetX).get(targetY));
                }
            }
        }
        // Castling
        if (piece.isWhite() && !piece.hasMoved() && board.getBoard().get(7).get(7).getPiece() != null && !board.getBoard().get(7).get(7).getPiece().hasMoved() && board.getBoard().get(7).get(7).getPiece().getType() == PieceType.ROOK) {
            //check no piece in way
            if(board.getBoard().get(7).get(5).getPiece() == null && board.getBoard().get(7).get(6).getPiece() == null){
                validMoves.add(board.getBoard().get(7).get(6));
            }
        }
        if (piece.isWhite() && !piece.hasMoved() && board.getBoard().get(7).get(0).getPiece() != null && !board.getBoard().get(7).get(0).getPiece().hasMoved() && board.getBoard().get(7).get(0).getPiece().getType() == PieceType.ROOK) {
            //check no piece in way
            if(board.getBoard().get(7).get(1).getPiece() == null && board.getBoard().get(7).get(2).getPiece() == null && board.getBoard().get(7).get(3).getPiece() == null){
                validMoves.add(board.getBoard().get(7).get(2));
            }



        }
        //castling for black pieces
        if (!piece.isWhite() && !piece.hasMoved()) {
            // King-side castling
            if (board.getBoard().get(7).get(7).getPiece() != null && !board.getBoard().get(7).get(7).getPiece().hasMoved() && board.getBoard().get(7).get(7).getPiece().getType() == PieceType.ROOK) {
                // check no piece in the way
                if (board.getBoard().get(7).get(5).getPiece() == null && board.getBoard().get(7).get(6).getPiece() == null && board.getBoard().get(7).get(4).getPiece() == null) {
                    validMoves.add(board.getBoard().get(7).get(5));
                }
            }
            // Queen-side castling
            if ( board.getBoard().get(7).get(0).getPiece() != null && !board.getBoard().get(7).get(0).getPiece().hasMoved() && board.getBoard().get(7).get(0).getPiece().getType() == PieceType.ROOK) {
                // check no piece in the way
                if (board.getBoard().get(7).get(1).getPiece() == null && board.getBoard().get(7).get(2).getPiece() == null) {
                    validMoves.add(board.getBoard().get(7).get(1));
                }
            }
        }
        return validMoves;
    }


    /**
     * Returns a list of potential moves for a king piece.
     *
     * @param piece the king piece
     * @return a list of potential moves for the king piece
     */
    private List<int[]> potentialKingMoves(Piece piece) {
        int x = piece.getX();
        int y = piece.getY();

        List<int[]> moves = new ArrayList<>();
        for (int[] offset : KING_OFFSETS) { // iterate through the offsets
            int newX = x + offset[0];
            int newY = y + offset[1];
            moves.add(new int[] { newX, newY });
        }

        return moves;
    }

}
