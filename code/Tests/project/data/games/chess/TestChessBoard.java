package project.data.games.chess;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.games.chess.*;
import project.data.matchmaking.Match;

import static org.junit.jupiter.api.Assertions.*;

public class TestChessBoard {
    @FXML
    GridPane grid;
    Match match;
    GridPane topGrid;
    GridPane bottomGrid;
    Button gamblePawn;
    Label counter;


    public ChessBoard quickSetUp(Piece... pieces) throws Exception {
        grid = create8x8GridPane();
        topGrid = create8x8GridPane();
        bottomGrid = create8x8GridPane();
        gamblePawn = new Button("Gamble Pawn");
        counter = new Label();
        ChessBoard b = new ChessBoard(grid, true, topGrid, bottomGrid, gamblePawn, counter, match);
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
            colConst.setPercentWidth(400.0 / 8);
            grid.getColumnConstraints().add(colConst);
        }
        // Create 8 equal rows
        for (int row = 0; row < 8; row++) {
            RowConstraints rowConst = new RowConstraints();
            rowConst.setPercentHeight(400.0 / 8);
            grid.getRowConstraints().add(rowConst);
        }
        return grid;
    }

    @AfterEach
    public void tearDown() throws Exception {
        // nothing to tear down
    }

    @Test
    public void testGetBoard() {
        // test board exists
        try {
            ChessBoard b = quickSetUp();
            Assertions.assertNotNull(b.getBoard());
        } catch (Exception e) {
            Assertions.fail("getBoard exist test failed");
        }
        //test board is 8x8
        try {
            ChessBoard b = quickSetUp();
            Assertions.assertEquals(8, b.getBoard().size());
            for (int i = 0; i < 8; i++) {
                Assertions.assertEquals(8, b.getBoard().get(i).size());
            }
        } catch (Exception e) {
            Assertions.fail("getBoard grid size test failed");
        }
    }

    @Test
    public void testInitializePieces() {
        // test board is empty
        try {
            ChessBoard b = quickSetUp();
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    Assertions.assertNull(b.getBoard().get(i).get(j).getPiece());
                }
            }
        } catch (Exception e) {
            Assertions.fail("initializePieces empty board test failed");
        }
        // test board has pieces
        try {
            Piece piece = new Rook(true, 0, 0);
            ChessBoard b = quickSetUp(piece);
            Assertions.assertNotNull(b.getBoard().get(0).get(0).getPiece());
        } catch (Exception e) {
            Assertions.fail("initializePieces piece test failed");
        }

    }
}