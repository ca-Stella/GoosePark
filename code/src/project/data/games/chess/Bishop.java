package project.data.games.chess;

import java.util.ArrayList;

/**
 * The Bishop class represents a bishop piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a bishop.
 *
 * @author
 * Eric Moore
 * Tysen Meroniuk
 */
public class Bishop extends Piece{
    /**
     * Constructs a Bishop piece with the specified color and position.
     *
     * @param white true if the bishop is white, false if black
     * @param x the x-coordinate of the bishop's position
     * @param y the y-coordinate of the bishop's position
     */
    public Bishop (boolean white, int x, int y) {
        super(PieceType.BISHOP, white, x, y);
    }

    /// Directions for bishop movement (diagonal)
    private static final int[][] BISHOP_DIRECTIONS = {{1, 1}, {1, -1}, {-1, -1}, {-1, 1}};

    /**
     * Returns a list of valid moves for a bishop piece.
     *
     * @param board the chess board
     * @param piece the bishop piece
     * @param logic the chess game logic
     * @return a list of valid moves for the bishop piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        for (int[] direction : BISHOP_DIRECTIONS) { // Iterate through all directions
            int newX = x + direction[0]; // Calculate new x-coordinate
            int newY = y + direction[1]; // Calculate new y-coordinate
            while (logic.isValidMove(newX, newY, piece, board)){ // Check if the move is valid
                if (board.getBoard().get(newX).get(newY).getPiece() != null && !logic.checkForCapture(newX, newY, piece, board)){
                    break;
                }
                else if(board.getBoard().get(newX).get(newY).getPiece() != null && logic.checkForCapture(newX, newY, piece, board)){
                    validMoves.add(board.getBoard().get(newX).get(newY));
                    break;
                }
                else{
                    validMoves.add(board.getBoard().get(newX).get(newY));
                }
                newX = newX + direction[0]; // Calculate new x-coordinate
                newY = newY + direction[1]; // Calculate new y-coordinate
            }
        }
        return validMoves;
    }
}
