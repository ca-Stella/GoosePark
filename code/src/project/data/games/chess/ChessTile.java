package project.data.games.chess;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class ChessTile extends StackPane {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";
    private Rectangle tile;
    private Rectangle overlay;

    // piece type marker

    private Text pieceText;

    public void setPieceType(String pieceType) {
        pieceText.setText(pieceType);
    }
    private Piece piece;

    private int x;

    private int y;

    public int getXtile() {
        return x;
    }

    public int getYtile() {
        return y;
    }


    public boolean hasPiece() {
        return piece != null;
    }

    public Piece getPiece() {
        if (piece == null) {
            return null;
        }
        return piece;
    }

    public void setValidMoveOverlay() {
        if (overlay == null) {
            overlay = new Rectangle(tile.getWidth(), tile.getHeight());
            overlay.setFill(Color.color(1, 1, 0, 0.36)); // 36% opaque yellow
            getChildren().add(overlay);
        }
    }

    public void setValidMoveCheck() {
        if (overlay == null) {
            overlay = new Rectangle(tile.getWidth(), tile.getHeight());
            overlay.setFill(Color.color(1, 0, 0, 0.36)); // 36% opaque yellow
            getChildren().add(overlay);
        }
    }

    public void resetOverlayTile() {
       if (overlay != null) {
           getChildren().remove(overlay);
           overlay = null;
       }
    }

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
    public void setPieceGlyph(String glyph) {
        pieceText.setText(glyph);
    }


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

