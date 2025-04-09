package project.data.games.chess;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    private ImageView pieceImageView;

    private static final Image WHITE_KING =
            new Image(ChessTile.class.getResource("/assets/chess/whiteKing.png").toExternalForm());
    private static final Image WHITE_QUEEN =
            new Image(ChessTile.class.getResource("/assets/chess/whiteQueen.png").toExternalForm());
    private static final Image WHITE_ROOK =
            new Image(ChessTile.class.getResource("/assets/chess/whiteRook.png").toExternalForm());
    private static final Image WHITE_BISHOP =
            new Image(ChessTile.class.getResource("/assets/chess/whiteBishop.png").toExternalForm());
    private static final Image WHITE_KNIGHT =
            new Image(ChessTile.class.getResource("/assets/chess/whiteKnight.png").toExternalForm());
    private static final Image WHITE_PAWN =
            new Image(ChessTile.class.getResource("/assets/chess/whitePawn.png").toExternalForm());

    // Load images for black pieces
    private static final Image BLACK_KING =
            new Image(ChessTile.class.getResource("/assets/chess/blackKing.png").toExternalForm());
    private static final Image BLACK_QUEEN =
            new Image(ChessTile.class.getResource("/assets/chess/blackQueen.png").toExternalForm());
    private static final Image BLACK_ROOK =
            new Image(ChessTile.class.getResource("/assets/chess/blackRook.png").toExternalForm());
    private static final Image BLACK_BISHOP =
            new Image(ChessTile.class.getResource("/assets/chess/blackBishop.png").toExternalForm());
    private static final Image BLACK_KNIGHT =
            new Image(ChessTile.class.getResource("/assets/chess/blackKnight.png").toExternalForm());
    private static final Image BLACK_PAWN =
            new Image(ChessTile.class.getResource("/assets/chess/blackPawn.png").toExternalForm());

    /**
     * Sets the piece type marker for the tile.
     *
     * @param pieceType the piece type marker
     */
    public void setPieceType(String pieceType) {
        pieceText.setText(pieceType);
    }

    private Piece piece; // the piece on the tile

    private int x; // x-coordinate of the tile

    private int y; // y-coordinate of the tile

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
        // return null if the tile is empty, else return the piece
        if (piece == null) {
            return null;
        }
        return piece;
    }

    /**
     * Sets the overlay for the tile to show a valid move.
     */
    public void setValidMoveOverlay() {
        if (overlay == null) { // if there is no overlay set a new overlay for valid move
            System.out.printf("Setting overlay to valid move\n");
            isHighlighted = true; // set the tile to highlighted
            overlay = new Rectangle(tile.getWidth(), tile.getHeight()); // create a new rectangle for the overlay
            overlay.setFill(Color.color(1, 1, 0, 0.36)); // 36% opaque yellow
            getChildren().add(overlay);
        }
    }

    /**
     * Sets the overlay for the tile to show a valid move check.
     */
    public void setValidMoveCheck() {
        if (overlay == null || isHighlighted) { // if there is no overlay or the tile is highlighted
            resetOverlayTile();
            isRed = true; // set the boolean associated with in check to true
            System.out.printf("Setting overlay to check\n");
            overlay = new Rectangle(tile.getWidth(), tile.getHeight()); // create a new rectangle for the overlay
            overlay.setFill(Color.color(1, 0, 0, 0.36)); // 36% opaque red
            getChildren().add(overlay);
        }
    }

    /**
     * Resets the overlay for the tile.
     */
    public void resetOverlayTile() {
       if (overlay != null) { //  if the overlay isn't null, remove it and change appropriate flags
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
        if(piece != null) {
            pieceImageView.setImage(getPieceImage(piece.getType(), piece.isWhite()));
        } else {
            pieceImageView.setImage(null);
        }
    }

    private Image getPieceImage(PieceType type, boolean isWhite) {
        if (isWhite) {
            switch (type) {
                case KING:
                    return WHITE_KING;
                case QUEEN:
                    return WHITE_QUEEN;
                case ROOK:
                    return WHITE_ROOK;
                case BISHOP:
                    return WHITE_BISHOP;
                case KNIGHT:
                    return WHITE_KNIGHT;
                case PAWN:
                    return WHITE_PAWN;
                default:
                    return null;
            }
        } else {
            switch (type) {
                case KING:
                    return BLACK_KING;
                case QUEEN:
                    return BLACK_QUEEN;
                case ROOK:
                    return BLACK_ROOK;
                case BISHOP:
                    return BLACK_BISHOP;
                case KNIGHT:
                    return BLACK_KNIGHT;
                case PAWN:
                    return BLACK_PAWN;
                default:
                    return null;
            }
        }
    }
    /**
     * Creates a new ChessTile object.
     *
     * @param light true if the tile is light, false if dark
     * @param x the x-coordinate of the tile
     * @param y the y-coordinate of the tile
     */
    public ChessTile(boolean light, int x, int y) {
        //create a new tile and set its dimensions and colors
        tile = new Rectangle();
        tile.setWidth(50);
        tile.setHeight(50);
        tile.setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));
        getChildren().add(tile);

        pieceImageView = new ImageView();
        pieceImageView.setFitWidth(50);  // Adjust these values as needed.
        pieceImageView.setFitHeight(50);
        // Add the ImageView on top of the tile.
        getChildren().add(pieceImageView);

        this.x = x;
        this.y = y;
        }

    /**
     * Creates a new ChessTile object specifically for showing captured pieces.
     *
     * @param x the x-coordinate of the tile
     * @param y the y-coordinate of the tile
     */
    public ChessTile(int x, int y) {
        //create a new tile and set its dimensions and colors
        tile = new Rectangle();
        tile.setWidth(25);
        tile.setHeight(25);
        tile.setFill(Color.web(LIGHT_TLE));
        getChildren().add(tile);

        pieceImageView = new ImageView();
        pieceImageView.setFitWidth(25);  // Adjust these values as needed.
        pieceImageView.setFitHeight(25);
        // Add the ImageView on top of the tile.
        getChildren().add(pieceImageView);

        this.x = x;
        this.y = y;
    }
}



