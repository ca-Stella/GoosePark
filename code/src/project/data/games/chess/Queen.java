package project.data.games.chess;

import java.util.ArrayList;
import java.util.List;

/**
 * The Queen class represents a queen piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a queen.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class Queen extends Piece{

    /**
     * Constructs a Queen piece with the specified color and position.
     *
     * @param white true if the queen is white, false if black
     * @param x the x-coordinate of the queen's position
     * @param y the y-coordinate of the queen's position
     */
    public Queen(boolean white, int x, int y) {
        super(PieceType.QUEEN, white, x, y);
    }
    // Offsets for the queen's potential moves
    private static final int[][] QUEEN_DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}, {-1, 1}, {1,-1}, {-1,-1}, {1,1}};

    /**
     * Returns a list of valid moves for a queen piece.
     *
     * @param board the chess board
     * @param piece the queen piece
     * @param logic the chess game logic
     * @return a list of valid moves for the queen piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        for (int [] direction : QUEEN_DIRECTIONS){ // for each direction check if its valid
            int newX = x + direction[0];
            int newY = y + direction[1];
            while (logic.isValidMove(newX, newY, piece, board)){
                if (board.getBoard().get(newX).get(newY).getPiece() != null && ! logic.checkForCapture(newX, newY, piece, board)){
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
