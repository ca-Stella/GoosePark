package chess;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Tile extends Rectangle {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";

    private Piece piece;

    public boolean hasPiece() {
        return piece != null;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public Tile(boolean light, int x, int y) {
        setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));

        }
}

