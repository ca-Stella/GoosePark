package chess;


import javafx.fxml.FXML;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Vector;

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
        ArrayList<ChessTile> validMoves = rook.showValidMoves(board, rook);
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

    }
    @Test
    public void rookValidCapture() throws Exception {
        // White rook at (4,4) and enemy pawn at (4,6)
        Rook rook = new Rook(true, 4, 4);
        Pawn enemyPawn = new Pawn(false, 4, 6);
        ChessBoard board = quickSetUp(rook, enemyPawn);

        ArrayList<ChessTile> validMoves = rook.showValidMoves(board, rook);

        boolean canCapture = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 6);
        assertTrue(canCapture);

        boolean canMovePastEnemy = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 7);
        assertFalse(canMovePastEnemy);
    }
    @Test
    public void showKnightValidMoves() throws Exception {
        // test for piece blocking all moves
        Knight knight = new Knight(true, 4, 4);
        Pawn pawn = new Pawn(true, 2, 3);
        Pawn pawn2 = new Pawn(true, 3, 2);
        Pawn pawn3 = new Pawn(true, 5, 2);
        Pawn pawn4 = new Pawn(true, 6, 3);
        Pawn pawn5 = new Pawn(true, 6, 5);
        Pawn pawn6 = new Pawn(true, 5, 6);
        Pawn pawn7 = new Pawn(true, 2, 5);
        Pawn pawn8 = new Pawn(true, 3, 6);
        board = quickSetUp(knight, pawn, pawn2, pawn3, pawn4, pawn5, pawn6, pawn7, pawn8);
        ArrayList<ChessTile> validMoves = knight.showValidMoves(board, knight);
        assertEquals(0, validMoves.size());
        boolean canMoveRightLUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 3);
        boolean canMoveLeftLUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 2);
        boolean canMoveLeftLDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 2);
        boolean canMoveRightLDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 6 && chessTile.getYtile() == 3);
        boolean canMoveUpLLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 6 && chessTile.getYtile() == 5);
        boolean canMoveUpLRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 6);
        boolean canMoveDownLLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 5);
        boolean canMoveDownLRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 6);



        assertFalse(canMoveDownLLeft);
        assertFalse(canMoveDownLRight);
        assertFalse(canMoveUpLLeft);
        assertFalse(canMoveRightLUp);
        assertFalse(canMoveRightLDown);
        assertFalse(canMoveUpLRight);
        assertFalse(canMoveLeftLDown);
        assertFalse(canMoveLeftLUp);



        // test for all moves open
        knight = new Knight(true, 4, 4);
        board = quickSetUp(knight);
        validMoves = knight.showValidMoves(board, knight);
        assertEquals(8, validMoves.size());
        canMoveRightLUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 3);
        canMoveLeftLUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 2);
        canMoveLeftLDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 2);
        canMoveRightLDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 6 && chessTile.getYtile() == 3);
        canMoveUpLLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 6 && chessTile.getYtile() == 5);
        canMoveUpLRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 6);
        canMoveDownLLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 5);
        canMoveDownLRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 6);



        assertTrue(canMoveDownLLeft);
        assertTrue(canMoveDownLRight);
        assertTrue(canMoveUpLLeft);
        assertTrue(canMoveRightLUp);
        assertTrue(canMoveRightLDown);
        assertTrue(canMoveUpLRight);
        assertTrue(canMoveLeftLDown);
        assertTrue(canMoveLeftLUp);

    }
    @Test
    public void knightValidCapture() throws Exception {
        // White knight at (4,4), friendly pawn at (3,3), enemy pawn at (2,3)
        Knight knight = new Knight(true, 4, 4);
        Pawn friendlyPawn = new Pawn(true, 3, 3);
        Pawn enemyPawn = new Pawn(false, 2, 3);
        board = quickSetUp(knight, friendlyPawn, enemyPawn);

        ArrayList<ChessTile> validMoves = knight.showValidMoves(board, knight);

        boolean canCapture = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 3);
        assertTrue(canCapture);
    }
    @Test
    public void kingShowValidMoves() throws Exception {
        // White king at (4,4), no other pieces
        King king = new King(true, 4, 4);
        board = quickSetUp(king);

        ArrayList<ChessTile> validMoves = king.showValidMoves(board, king);

        // A king in the center typically has 8 possible moves
        assertEquals(8, validMoves.size());

        // Check a few expected squares, e.g. (3,4), (5,5), etc.
        boolean canMoveUp = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 4);
        boolean canMoveUpRight = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 5);
        boolean canMoveRight = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 5);
        boolean canMoveDownRight = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 5);
        boolean canMoveDown = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 4);
        boolean canMoveDownLeft = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 3);
        boolean canMoveLeft = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        boolean canMoveUpLeft = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 3);

        assertTrue(canMoveUp);
        assertTrue(canMoveUpRight);
        assertTrue(canMoveRight);
        assertTrue(canMoveDownRight);
        assertTrue(canMoveDown);
        assertTrue(canMoveDownLeft);
        assertTrue(canMoveLeft);
        assertTrue(canMoveUpLeft);

        king = new King(true, 4, 4);
        Pawn friendlyPawn = new Pawn(true, 4, 5);
        board = quickSetUp(king, friendlyPawn);

        validMoves = king.showValidMoves(board, king);

        // The king should NOT be able to move onto (4,5) because a friendly piece is there.
        canMoveRight = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 5);
        assertFalse(canMoveRight);

        // The other 7 surrounding squares (if not blocked by edges) should still be valid.
        // e.g., up, down, left, diagonals (except the one blocked by friendly piece).
        // Check that we have 7 valid moves total (assuming no board edge).
        assertEquals(7, validMoves.size());
    }
    @Test
    public void KingValidShortCastle() throws Exception {
        // White king at (7,4) and white rook at (7,7) with clear squares between.
        King whiteKing = new King(true, 7, 4);
        Rook whiteRook = new Rook(true, 7, 7);
        board = quickSetUp(whiteKing, whiteRook);

        ArrayList<ChessTile> validMoves = whiteKing.showValidMoves(board, whiteKing);

        boolean canShortCastle = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 6);
        assertTrue(canShortCastle);
    }
    @Test
    public void KingValidLongCastleBlocked() throws Exception {
        // White king at (7,4), white rook at (7,0), and a friendly bishop at (7,2) blocking the path.
        King whiteKing = new King(true, 7, 4);
        Rook whiteRook = new Rook(true, 7, 0);
        Bishop friendlyBishop = new Bishop(true, 7, 2);
        board = quickSetUp(whiteKing, whiteRook, friendlyBishop);

        ArrayList<ChessTile> validMoves = whiteKing.showValidMoves(board, whiteKing);

        boolean canLongCastle = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 2);
        assertFalse(canLongCastle, "King should not be able to long castle because (7,2) is blocked.");
    }
    @Test
    public void KingValidMovesNoCastleAfterKingMoved() throws Exception {
        // White king at (7,4) and white rook at (7,7)
        King whiteKing = new King(true, 7, 4);
        Rook whiteRook = new Rook(true, 7, 7);
        board = quickSetUp(whiteKing, whiteRook);

        // Simulate that the king has moved previously.
        whiteKing.setHasMoved(true);

        ArrayList<ChessTile> validMoves = whiteKing.showValidMoves(board, whiteKing);

        boolean canShortCastle = validMoves.stream()
                .anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 6);
        assertFalse(canShortCastle);
    }
    @Test
    public void validKingCapture() throws Exception {
        // White king at (4,4), black pawn at (3,4) (directly above the king)
        King king = new King(true, 4, 4);
        Pawn enemyPawn = new Pawn(false, 3, 4);
        board = quickSetUp(king, enemyPawn);

        ArrayList<ChessTile> validMoves = king.showValidMoves(board, king);

        // The king should be able to capture the enemy at (3,4).
        boolean canCapture = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 4);
        assertTrue(canCapture);
    }

    @Test
    public void showQueenValidMoves() throws Exception {
        // test for all moves blocked
        Queen queen = new Queen(true, 4, 4);
        Pawn pawn = new Pawn(true, 4, 3);
        Pawn pawn2 = new Pawn(true, 4, 5);
        Pawn pawn3 = new Pawn(true, 5, 4);
        Pawn pawn4 = new Pawn(true, 3, 4);
        Pawn pawn5 = new Pawn(true, 5, 5);
        Pawn pawn6 = new Pawn(true, 5, 3);
        Pawn pawn7 = new Pawn(true, 3, 5);
        Pawn pawn8 = new Pawn(true, 3, 3);
        board = quickSetUp(queen, pawn, pawn2, pawn3, pawn4, pawn5, pawn6, pawn7, pawn8);
        ArrayList<ChessTile> validMoves = queen.showValidMoves(board, queen);
        assertEquals(0, validMoves.size());
        boolean canMoveRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 5);
        boolean canMoveLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 3);
        boolean canMoveUpRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 5);
        boolean canMoveUpLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 3);
        boolean canMoveDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 4);
        boolean canMoveUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 4);
        boolean canMoveDownLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 3);
        boolean canMoveDownRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 5);



        assertFalse(canMoveDownLeft);
        assertFalse(canMoveDownRight);
        assertFalse(canMoveUpLeft);
        assertFalse(canMoveUpRight);
        assertFalse(canMoveRight);
        assertFalse(canMoveLeft);
        assertFalse(canMoveDown);
        assertFalse(canMoveUp);



        // test for all moves open
        queen = new Queen(true, 4, 4);
        board = quickSetUp(queen);
        validMoves = queen.showValidMoves(board, queen);
        assertEquals(27, validMoves.size());
        canMoveRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 7);
        canMoveLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 0);
        canMoveUpRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 1 && chessTile.getYtile() == 7);
        canMoveUpLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 0 && chessTile.getYtile() == 0);
        canMoveDown = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 4);
        canMoveUp = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 0 && chessTile.getYtile() == 4);
        canMoveDownLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 1);
        canMoveDownRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 7);



        assertTrue(canMoveRight);
        assertTrue(canMoveLeft);
        assertTrue(canMoveUpRight);
        assertTrue(canMoveUpLeft);
        assertTrue(canMoveDown);
        assertTrue(canMoveUp);
        assertTrue(canMoveDownLeft);
        assertTrue(canMoveDownRight);
    }
    @Test
    public void queenValidCapture() throws Exception {
        // White queen at (4,4), black pawn at (4,7) (same column, below)
        Queen queen = new Queen(true, 4, 4);
        Pawn enemyPawn = new Pawn(false, 4, 7);
        board = quickSetUp(queen, enemyPawn);

        ArrayList<ChessTile> validMoves = queen.showValidMoves(board, queen);

        boolean canCapture = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 4 && chessTile.getYtile() == 7);
        assertTrue(canCapture);
    }
    @Test
    public void showBishopValidMoves() throws Exception {
        // test for all moves open
        Bishop bishop = new Bishop(true, 4, 4);
        Pawn pawn = new Pawn(true, 5, 5);
        Pawn pawn2 = new Pawn(true, 5, 3);
        Pawn pawn3 = new Pawn(true, 3, 3);
        Pawn pawn4 = new Pawn(true, 3, 5);
        board = quickSetUp(bishop, pawn, pawn2, pawn3, pawn4);
        ArrayList<ChessTile> validMoves = bishop.showValidMoves(board, bishop);
        assertEquals(0, validMoves.size());
        boolean canMoveUpRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 5);
        boolean canMoveUpLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 3 && chessTile.getYtile() == 3);
        boolean canMoveDownRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 5);
        boolean canMoveDownLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 5 && chessTile.getYtile() == 3);
        assertFalse(canMoveUpRight);
        assertFalse(canMoveUpLeft);
        assertFalse(canMoveDownRight);
        assertFalse(canMoveDownLeft);


        // test for all moves open
        bishop = new Bishop(true, 4, 4);
        board = quickSetUp(bishop);
        validMoves = bishop.showValidMoves(board, bishop);
        assertEquals(13, validMoves.size());
        canMoveUpRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 1 && chessTile.getYtile() == 7);
        canMoveUpLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 0 && chessTile.getYtile() == 0);
        canMoveDownRight = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 7);
        canMoveDownLeft = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 7 && chessTile.getYtile() == 1);
        assertTrue(canMoveUpRight);
        assertTrue(canMoveUpLeft);
        assertTrue(canMoveDownRight);
        assertTrue(canMoveDownLeft);
    }
    @Test
    public void bishopValidCapture() throws Exception {
        // White bishop at (4,4), black pawn at (2,2) (diagonally up-left)
        Bishop bishop = new Bishop(true, 4, 4);
        Pawn enemyPawn = new Pawn(false, 2, 2);
        board = quickSetUp(bishop, enemyPawn);

        ArrayList<ChessTile> validMoves = bishop.showValidMoves(board, bishop);

        boolean canCapture = validMoves.stream().anyMatch(chessTile -> chessTile.getXtile() == 2 && chessTile.getYtile() == 2);
        assertTrue(canCapture);
    }

    @Test
    public void getX() {
        // Create a piece (e.g., Pawn) with x=6, y=3
        Pawn pawn = new Pawn(true, 6, 3);
        // Verify getX returns 6
        assertEquals(6, pawn.getX());
    }

    @Test
    public void setX() {
        Pawn pawn = new Pawn(true, 6, 3);
        pawn.setX(5); // Change x to 5
        assertEquals(5, pawn.getX());
    }

    @Test
    public void getY() {
        Pawn pawn = new Pawn(true, 6, 3);
        // Verify getY returns 3
        assertEquals(3, pawn.getY());
    }

    @Test
    public void setY() {
        Pawn pawn = new Pawn(true, 6, 3);
        pawn.setY(2); // Change y to 2
        assertEquals(2, pawn.getY());
    }

    @Test
    public void getType() {
        // Assuming Pawn automatically sets its type to PieceType.PAWN
        Pawn pawn = new Pawn(true, 6, 3);
        assertEquals(PieceType.PAWN, pawn.getType());
    }

    @Test
    public void isWhite() {
        // Test a white pawn
        Pawn whitePawn = new Pawn(true, 6, 3);
        assertTrue(whitePawn.isWhite());

        // Test a black pawn
        Pawn blackPawn = new Pawn(false, 1, 4);
        assertFalse(blackPawn.isWhite());
    }
}