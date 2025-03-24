package chess;


import javafx.fxml.FXML;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.Before;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.Callable;

import static org.junit.jupiter.api.Assertions.*;

public class TestChessGameLogic {
    @FXML
    GridPane grid;
    ChessGameLogic chessGameLogic;
    ChessBoard board;

    public ChessBoard quickSetUp(Piece ... pieces) throws Exception {
        grid = create8x8GridPane();
        ChessBoard b = new ChessBoard(grid);
        for (Piece piece : pieces) {
            b.getBoard().get(piece.getX()).get(piece.getY()).setPiece(piece);
        }
        return b;
    }
    public GridPane create8x8GridPane() {
        GridPane grid = new GridPane();

        // Create 8 equal columns
        for (int col = 0; col < 8; col++) {
            ColumnConstraints colConst = new ColumnConstraints();
            colConst.setPercentWidth(100.0 / 8);
            grid.getColumnConstraints().add(colConst);
        }
        // Create 8 equal rows
        for (int row = 0; row < 8; row++) {
            RowConstraints rowConst = new RowConstraints();
            rowConst.setPercentHeight(100.0 / 8);
            grid.getRowConstraints().add(rowConst);
        }
        return grid;
    }
    @BeforeEach
    public void setUp() throws Exception {
        grid = create8x8GridPane();
        new ChessBoard(grid);
        chessGameLogic = new ChessGameLogic();
    }
    @AfterEach
    public void tearDown() throws Exception {


    }

    @Test
    public void checkForCheck() throws Exception {
    }

    @Test
    public void checkForCheckmate() {
    }

    @Test
    public void checkForForcedStalemate() {
    }

    @Test
    public void gambleSuccess() {
    }

    @Test
    public void isValidMove() {
    }

    @Test
    public void checkForCapture() {
    }
}