package chess;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;

public class ChessBoard {
    private GridPane grid;
    private static final int BOARD_SIZE = 8;
    private ArrayList<ArrayList<Tile>> board = new ArrayList<>();
    public ChessBoard(GridPane grid) {
        this.grid = grid;
        initializeBoard();
    }
    @FXML
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            board.add(new ArrayList<>());
            for (int j = 0; j < BOARD_SIZE; j++) {
                Tile tile = new Tile(((i + j) % 2 == 0), i, j);
                board.get(i).add(tile);
                grid.add(tile, j, i);

                tile.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                    System.out.println("Tile clicked: " + tile.getXtile() + " " + tile.getYtile());
                });
            }
        }
    }
    private void movePiece(){

    }
    private void gamblePawn(Piece piece){
        
    }
}
