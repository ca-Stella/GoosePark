package project.data.games.chess;


import javafx.fxml.FXML;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import project.data.games.chess.*;

public class TestChessTile {

    @FXML
    GridPane grid;

    public ChessBoard quickSetUp(Piece ... pieces) throws Exception {
        grid = create8x8GridPane();
        ChessBoard b = new ChessBoard(grid, true);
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
    }

    @Test
    public void testSetPieceType() {
    }

    @Test
    public void testGetXtile() throws Exception {
        // test x tile is correct
        //create a new piece
        Pawn pawn = new Pawn(true, 1, 1);
        //create a new board
        ChessBoard b = quickSetUp(pawn);
        //get the tile
        ChessTile tile = b.getBoard().get(1).get(1);
        //check if the x tile is correct
        Assertions.assertEquals(1, tile.getXtile());
        //check if the x tile is incorrect
        Assertions.assertNotEquals(2, tile.getXtile());
    }

    @Test
    public void testGetYtile() throws Exception {
        // test y tile is correct
        //create a new piece
        Pawn pawn = new Pawn(true, 1, 1);
        //create a new board
        ChessBoard b = quickSetUp(pawn);
        //get the tile
        ChessTile tile = b.getBoard().get(1).get(1);
        //check if the y tile is correct
        Assertions.assertEquals(1, tile.getYtile());
        //check if the y tile is incorrect
        Assertions.assertNotEquals(2, tile.getYtile());

    }

    @Test
    public void testHasPiece() throws Exception{
        // test has piece is correct
        //create a new piece
        Pawn pawn = new Pawn(true, 1, 1);
        //create a new board
        ChessBoard b = quickSetUp(pawn);
        //get the tile
        ChessTile tile = b.getBoard().get(1).get(1);
        //check if the tile has a piece
        Assertions.assertTrue(tile.hasPiece());
        //check if the tile does not have a piece
        Assertions.assertFalse(b.getBoard().get(2).get(2).hasPiece());
    }

    @Test
    public void testGetPiece() throws Exception{
        // test get piece is correct
        //create a new piece
        Pawn pawn = new Pawn(true, 1, 1);
        //create a new board
        ChessBoard b = quickSetUp(pawn);
        //get the tile
        ChessTile tile = b.getBoard().get(1).get(1);
        //check if the piece is correct
        Assertions.assertEquals(pawn, tile.getPiece());
        //check if the piece is incorrect
        Assertions.assertNotEquals(new Pawn(true, 2, 2), tile.getPiece());
    }

    @Test
    public void testSetPiece() throws Exception{
        // test set piece is correct
        //create a new piece
        Pawn pawn = new Pawn(true, 1, 1);
        //create a new board
        ChessBoard b = quickSetUp();
        //get the tile
        ChessTile tile = b.getBoard().get(1).get(1);
        //set the piece
        tile.setPiece(pawn);
        //check if the piece is correct
        Assertions.assertEquals(pawn, tile.getPiece());
        //check if the piece is incorrect
        Assertions.assertNotEquals(new Pawn(true, 2, 2), tile.getPiece());
    }
}