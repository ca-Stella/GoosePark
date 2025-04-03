package project.data.games.chess;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * The ChessTile class represents a tile on a chess board.
 * It extends the StackPane class and provides the implementation for showing a tile on a chess board.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class ChessTile extends StackPane {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";
    private Rectangle tile;
    public Rectangle overlay = null; // overlay for valid moves
    private boolean isHighlighted = false; // true if the tile is highlighted
    public boolean isRed = false; // true if the tile is red
    // piece type marker

    private Text pieceText;

    /**
     * Sets the piece type marker for the tile.
     *
     * @param pieceType the piece type marker
     */
    public void setPieceType(String pieceType) {
        pieceText.setText(pieceType);
    }

    private Piece piece;

    private int x;

    private int y;

    /**
     * Returns the x-coordinate of the tile.
     *
     * @return the x-coordinate of the tile
     */
    public int getXtile() {
        return x;
    }

    /**
     * Returns the y-coordinate of the tile.
     *
     * @return the y-coordinate of the tile
     */
    public int getYtile() {
        return y;
    }

    /**
     * Returns true if the tile has a piece, false otherwise.
     *
     * @return true if the tile has a piece, false otherwise
     */
    public boolean hasPiece() {
        return piece != null;
    }

    /**
     * Returns the piece on the tile.
     *
     * @return the piece on the tile
     */
    public Piece getPiece() {
        if (piece == null) {
            return null;
        }
        return piece;
    }

    /**
     * Sets the overlay for the tile to show a valid move.
     */
    public void setValidMoveOverlay() {
        if (overlay == null) {
            System.out.printf("Setting overlay to valid move\n");
            isHighlighted = true;
            overlay = new Rectangle(tile.getWidth(), tile.getHeight());
            overlay.setFill(Color.color(1, 1, 0, 0.36)); // 36% opaque yellow
            getChildren().add(overlay);
        }
    }

    /**
     * Sets the overlay for the tile to show a valid move check.
     */
    public void setValidMoveCheck() {
        if (overlay == null || isHighlighted) {
            resetOverlayTile();
            isRed = true;
            System.out.printf("Setting overlay to check\n");
            overlay = new Rectangle(tile.getWidth(), tile.getHeight());
            overlay.setFill(Color.color(1, 0, 0, 0.36)); // 36% opaque red
            getChildren().add(overlay);
        }
    }

    /**
     * Resets the overlay for the tile.
     */
    public void resetOverlayTile() {
       if (overlay != null) {
           getChildren().remove(overlay);
           overlay = null;
           isHighlighted = false;
       }
    }

    /**
     * Sets the piece on the tile.
     *
     * @param piece the piece to set on the tile
     */
    public void setPiece(Piece piece) {
        this.piece = piece;
        if(piece!=null) {
            String glyph = getUnicodeGlyph(piece.getType(), piece.isWhite(), piece);
            setPieceGlyph(glyph);
//            setPieceType(piece.getType().toString());
        }else {
            setPieceGlyph("");
        }
        this.piece = piece;
    }

    /**
     * Returns the unicode glyph for the piece.
     *
     * @param type the type of the piece
     * @param white true if the piece is white, false if black
     * @param piece the piece
     * @return the unicode glyph for the piece
     */
    private String getUnicodeGlyph(PieceType type, boolean white, Piece piece) {
            switch (type) {
                case KING:   return piece.isWhite() ? "\u2654" : "\u265A"; // ♔ or ♚
                case QUEEN:  return piece.isWhite() ? "\u2655" : "\u265B"; // ♕ or ♛
                case ROOK:   return piece.isWhite() ? "\u2656" : "\u265C"; // ♖ or ♜
                case BISHOP: return piece.isWhite() ? "\u2657" : "\u265D"; // ♗ or ♝
                case KNIGHT: return piece.isWhite() ? "\u2658" : "\u265E"; // ♘ or ♞
                case PAWN:   return piece.isWhite() ? "\u2659" : "\u265F"; // ♙ or ♟
                default:     return "";
            }
    }

    /**
     * Sets the piece glyph for the tile.
     *
     * @param glyph the piece glyph
     */
    public void setPieceGlyph(String glyph) {
        pieceText.setText(glyph);
    }

    /**
     * Creates a new ChessTile object.
     *
     * @param light true if the tile is light, false if dark
     * @param x the x-coordinate of the tile
     * @param y the y-coordinate of the tile
     */
    public ChessTile(boolean light, int x, int y) {
        tile = new Rectangle();
        tile.setWidth(50);
        tile.setHeight(50);
        tile.setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));
        getChildren().add(tile);

        pieceText = new Text("");
        pieceText.setFont(new Font("Arial Unicode MS", 36));
        pieceText.setX(10);
        pieceText.setY(10);
        getChildren().add(pieceText);

        this.x = x;
        this.y = y;
        }
}

