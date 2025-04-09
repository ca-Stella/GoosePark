package project.data.games.chess;

import java.util.ArrayList;
import java.util.List;

/**
 * The Knight class represents a knight piece in a chess game.
 * It extends the Piece class and provides the implementation for showing valid moves for a knight.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class Knight extends Piece {

    /**
     * Constructs a Knight piece with the specified color and position.
     *
     * @param white true if the knight is white, false if black
     * @param x the x-coordinate of the knight's position
     * @param y the y-coordinate of the knight's position
     */
    public Knight(boolean white, int x, int y) {
        super(PieceType.KNIGHT, white, x, y);
    }


    private static final int[][] KNIGHT_OFFSETS = {
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };

    /**
     * Returns a list of valid moves for a knight piece.
     *
     * @param board the chess board
     * @param piece the knight piece
     * @param logic the chess game logic
     * @return a list of valid moves for the knight piece
     */
    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        List<int[]> potentialMoves = potentialKnightMoves(piece);
        for (int[] move : potentialMoves) { // for each potential move check if its valid
            int targetX = move[0];
            int targetY = move[1];
            if (logic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() == null) {
                validMoves.add(board.getBoard().get(targetX).get(targetY));
            }
            else if (logic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() != null) {
                if (logic.checkForCapture(targetX, targetY, piece, board)){
                    validMoves.add(board.getBoard().get(targetX).get(targetY));
                }
            }
        }

        return validMoves;
    }

    /**
     * Returns a list of potential moves for a knight piece.
     *
     * @param piece the knight piece
     * @return a list of potential moves for the knight piece
     */
    private List<int[]> potentialKnightMoves(Piece piece) {
        int x = piece.getX();
        int y = piece.getY();

        List<int[]> moves = new ArrayList<>();
        for (int[] offset : KNIGHT_OFFSETS) { // for each offset, calculate the new position
            int newX = x + offset[0];
            int newY = y + offset[1];
            moves.add(new int[] { newX, newY });
        }

        return moves;
    }
}
