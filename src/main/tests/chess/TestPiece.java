package chess;


import javafx.fxml.FXML;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TestPiece {
    @FXML
    GridPane grid;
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

    @BeforeEach
    public void setUp() throws Exception {


    }

    @AfterEach
    public void tearDown() throws Exception {
    }

    @Test
    public void showPawnValidMoves() throws Exception {
        // test pawn that hasn't moved with nothing blocking potential moves
        Pawn pawn = new Pawn(true, 6, 3);
        board = quickSetUp(pawn);
        ArrayList<ChessTile> validMoves = pawn.showValidMoves(board, pawn);
        assertEquals(2, validMoves.size());
        boolean canMove1space = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 3);
        boolean canMove2spaces = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        assertTrue(canMove1space);
        assertTrue(canMove2spaces);

        // test pawn that has not moved with piece blocking the second space
        Pawn pawn2 = new Pawn(false, 4, 3);
        board = quickSetUp(pawn, pawn2);
        validMoves = pawn.showValidMoves(board, pawn);
        assertEquals(1, validMoves.size());
        canMove1space = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 3);
        canMove2spaces = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        assertTrue(canMove1space);
        assertFalse(canMove2spaces);

        // test pawn that has moved, should only have 1 space
        pawn2 = new Pawn(true, 1, 3);
        board = quickSetUp(pawn, pawn2);
        board.movePiece(5, 3, pawn);
        board.movePiece(5, 3, pawn2);
        validMoves = pawn.showValidMoves(board, pawn);
        assertEquals(1, validMoves.size());
        canMove1space = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        canMove2spaces = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 3);
        assertTrue(canMove1space);
        assertFalse(canMove2spaces);

    }

    @Test
    public void validPawnCapture() throws Exception {
        // checking capturing any opponent piece is valid with a pawn
        Pawn pawn = new Pawn(true, 6, 6);
        Pawn pawn2 = new Pawn(false, 5, 7);
        Pawn pawn3 = new Pawn(false, 5, 5);
        board = quickSetUp(pawn, pawn2, pawn3);
        ArrayList<ChessTile> validMoves = pawn.showValidMoves(board, pawn);
        assertEquals(4, validMoves.size());
        boolean canMove1space = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 6);
        boolean canMove2spaces = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 6);
        assertTrue(canMove1space);
        assertTrue(canMove2spaces);
        boolean canCapture1 = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 7);
        boolean canCapture2 = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 5);
        assertTrue(canCapture1);
        assertTrue(canCapture2);

        // en passant test
        pawn = new Pawn(true, 6, 4);
        pawn2 = new Pawn(false, 1, 5);
        pawn3 = new Pawn(false, 1, 7);
        board = quickSetUp(pawn, pawn2, pawn3);
        board.movePiece(4, 4, pawn);
        board.movePiece(4, 0, pawn3);
        board.movePiece(4, 3, pawn);
        board.movePiece(4, 2, pawn2);
        validMoves = pawn.showValidMoves(board, pawn);
        assertEquals(2, validMoves.size());
        canMove1space = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 4);
        canCapture1 = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 5);
        assertTrue(canMove1space);
        assertTrue(canCapture1);


    }
    @Test
    public void showRookValidMoves() throws Exception{
        // test for piece blocking all moves
        Rook rook = new Rook(true, 5, 3);
        Pawn pawn = new Pawn(true, 5, 4);
        Pawn pawn2 = new Pawn(true, 5, 2);
        Pawn pawn3 = new Pawn(true, 6, 3);
        Pawn pawn4 = new Pawn(true, 4, 3);
        board = quickSetUp(rook, pawn, pawn2, pawn3, pawn4);
        ArrayList<ChessTile> validMoves = pawn.showValidMoves(board, rook);
        assertEquals(0, validMoves.size());
        boolean canMoveRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 4);
        boolean canMoveLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 2);
        boolean canMoveUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        boolean canMoveBack = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 6 && chessTile.getYtile() == 3);
        assertFalse(canMoveRight);
        assertFalse(canMoveLeft);
        assertFalse(canMoveUp);
        assertFalse(canMoveBack);


        // test for all moves open
        rook = new Rook(true, 4, 4);
        board = quickSetUp(rook);
        validMoves = rook.showValidMoves(board, rook);
        assertEquals(14, validMoves.size());
        canMoveUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 0 && chessTile.getYtile() == 4);
        canMoveBack = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 4);
        canMoveLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 0);
        canMoveRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 7);
        assertTrue(canMoveUp);
        assertTrue(canMoveBack);
        assertTrue(canMoveLeft);
        assertTrue(canMoveRight);


        // test for piece

    }
    @Test
    public void showKnightValidMoves() {
    }
    @Test
    public void showKingValidMoves() {
    }
    @Test
    public void showQueenValidMoves() {
    }
    @Test
    public void showBishopValidMoves() {
    }

    @Test
    public void getX() {
    }

    @Test
    public void setX() {
    }

    @Test
    public void getY() {
    }

    @Test
    public void setY() {
    }

    @Test
    public void getType() {
    }

    @Test
    public void isWhite() {
    }
}