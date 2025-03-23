package project.data.games.chess;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;

public class ChessBoard {
    private GridPane grid;
    private static final int BOARD_SIZE = 8;
    private ArrayList<ArrayList<ChessTile>> board = new ArrayList<>();
    public ChessBoard(GridPane grid) {
        this.grid = grid;
        initializeBoard();
    }
    private boolean moveEnabled = false;
    private Piece selectedPiece;

    public void initializeBoard() {}

    private void initializePieces(){}


    private void movePiece(int targetx, int targety, Piece piece){}

    private void gamblePawn(Piece piece){
        
    }
}
