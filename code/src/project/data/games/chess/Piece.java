package project.data.games.chess;

import java.util.ArrayList;

/**
 * The Piece class represents a piece in a chess game.
 * It provides the implementation for showing valid moves for a piece.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public abstract class Piece {
    private final PieceType type;
    private final boolean white;
    private int x;
    private int y;
    private boolean hasMoved;

    /**
     * Constructs a Piece with the specified type, color, and position.
     *
     * @param type the type of the piece
     * @param white true if the piece is white, false if black
     * @param x the x-coordinate of the piece's position
     * @param y the y-coordinate of the piece's position
     */
    public Piece(PieceType type, boolean white, int x, int y) {
        this.type = type;
        this.white = white;
        this.x = x;
        this.y = y;
        this.hasMoved = false;
    }

    /**
     * Returns a list of valid moves for a piece.
     *
     * @param board the chess board
     * @param piece the piece
     * @param logic the chess game logic
     * @return a list of valid moves for the piece
     */
    public abstract ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece, ChessGameLogic logic);


    /**
     * Returns the x-coordinate of the piece's position.
     *
     * @return the x-coordinate of the piece's position
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x-coordinate of the piece's position.
     *
     * @param x the x-coordinate of the piece's position
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Returns the y-coordinate of the piece's position.
     *
     * @return the y-coordinate of the piece's position
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y-coordinate of the piece's position.
     *
     * @param y the y-coordinate of the piece's position
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Returns the type of the piece.
     *
     * @return the type of the piece
     */
    public PieceType getType() {
        return type;
    }

    /**
     * Returns true if the piece is white, false if black.
     *
     * @return true if the piece is white, false if black
     */
    public boolean isWhite() {
        return white;
    }

    /**
     * Returns true if the piece has moved, false otherwise.
     *
     * @return true if the piece has moved, false otherwise
     */
    public boolean hasMoved() {
        return hasMoved;
    }

    /**
     * Sets whether the piece has moved.
     *
     * @param hasMoved true if the piece has moved, false otherwise
     */
    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }
}
