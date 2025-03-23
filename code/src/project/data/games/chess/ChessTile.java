package project.data.games.chess;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ChessTile extends Rectangle {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";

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
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public ChessTile(boolean light, int x, int y) {
        setWidth(50);
        setHeight(50);
        setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));
        this.x = x;
        this.y = y;
        }
}

