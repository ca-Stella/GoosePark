package chess;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class ChessTile extends StackPane {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";
    private Rectangle tile;
    private Boolean light;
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
        return piece;
    }
    public void setValidMoveColor(Color color) {
        if (overlay == null) {
            overlay = new Rectangle(tile.getWidth(), tile.getHeight());
            overlay.setFill(Color.color(1, 1, 0, 0.36)); // 30% opaque yellow
            getChildren().add(overlay);
        }



    }
    public void resetOutlineColor(Color color) {
       if (overlay != null) {
           getChildren().remove(overlay);
           overlay = null;
       }
    }

    public void setPiece(Piece piece) {
        if(piece!=null) {
            setPieceType(piece.getType().toString());
        }else {
            setPieceType("");
        }
        this.piece = piece;
    }

    public void setAvailableText(){
        pieceText.setText("X");
    }
    public void setClearText(){
        pieceText.setText("");
    }

    public ChessTile(boolean light, int x, int y) {
        tile = new Rectangle();
        tile.setWidth(50);
        tile.setHeight(50);
        tile.setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));
        getChildren().add(tile);

        pieceText = new Text("");
        pieceText.setX(10);
        pieceText.setY(10);
        getChildren().add(pieceText);

        this.x = x;
        this.y = y;
        this.light = light;
        }
}

