package chess;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class ChessTile extends StackPane {
    private String LIGHT_TLE = "#feb";
    private String DARK_TILE = "#582";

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
        Rectangle r = new Rectangle();
        r.setWidth(50);
        r.setHeight(50);
        r.setFill(light ? Color.web(LIGHT_TLE) : Color.web(DARK_TILE));
        getChildren().add(r);

        pieceText = new Text("");
        pieceText.setX(10);
        pieceText.setY(10);
        getChildren().add(pieceText);

        this.x = x;
        this.y = y;
        }
}

