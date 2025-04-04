package project.data.games.chess;

import java.util.ArrayList;

/**
 * The Rook class represents a rook piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a rook.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class Rook extends Piece{

    /**
     * Constructs a Rook piece with the specified color and position.
     *
     * @param white true if the rook is white, false if black
     * @param x the x-coordinate of the rook's position
     * @param y the y-coordinate of the rook's position
     */
    public Rook (boolean white, int x, int y) {
        super(PieceType.ROOK, white, x, y);
    }
    private static final int[][] ROOK_DIRECTIONS = new int[][]{
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };
    // Offsets for the rook's potential moves

    /**
     * Returns a list of valid moves for a rook piece.
     *
     * @param board the chess board
     * @param piece the rook piece
     * @param logic the chess game logic
     * @return a list of valid moves for the rook piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        for (int[] direction : ROOK_DIRECTIONS) { // for each direction check if its valid
            int newX = x + direction[0];
            int newY = y + direction[1];
            while (logic.isValidMove(newX, newY, piece, board)){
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
                newX = newX + direction[0];
                newY = newY + direction[1];
            }
        }
        return validMoves;
    }
}
