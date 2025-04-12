package project.data.games.chess;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import project.data.games.chess.*;
import project.data.matchmaking.Match;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

public class TestChessGameLogic extends ApplicationTest {
    @FXML
    GridPane grid;
    ChessGameLogic chessGameLogic;
    ChessBoard board;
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
            //add piece to white or black pieces list
            if (piece.isWhite()) {
                b.whitePieces.add(piece);
            } else {
                b.blackPieces.add(piece);
            }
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
        grid = create8x8GridPane();
        topGrid = create8x8GridPane();
        bottomGrid = create8x8GridPane();
        gamblePawn = new Button("Gamble Pawn");
        counter = new Label();
        new ChessBoard(grid, true, topGrid, bottomGrid, gamblePawn, counter, match);
        chessGameLogic = new ChessGameLogic(board, 0.0);
    }
    @AfterEach
    public void tearDown() throws Exception {
    }

//    @BeforeAll
//    public static void initJFX() throws InterruptedException {
//        // Only run Platform.startup once.
//        //check if toolkit is already initialized
//        if (Platform.isFxApplicationThread()) {
//            return; // JavaFX is already initialized
//        }
//        final CountDownLatch latch = new CountDownLatch(1);
//        Platform.startup(() -> {
//            // no-op
//            latch.countDown();
//        });
//        latch.await();
//    }

    @Test
    public void checkForCheckWhiteKing() throws Exception {
        //create pieces
        King king = new King(true, 7, 7);
        Pawn pawn = new Pawn(false, 5, 5);

        //check that if king moves into check, checkForCheck returns 1
        ChessBoard b = quickSetUp(king, pawn);
        Assertions.assertEquals(1, chessGameLogic.checkForCheck(b, king, 6, 6, false));
    }
    @Test
    public void checkForCheckBlackKing() throws Exception {
        //create pieces
        King king = new King(false, 3, 0);
        Pawn pawn = new Pawn(true, 5, 5);

        //setup board
        ChessBoard b = quickSetUp(king, pawn);

        b.flipBoard();

        Assertions.assertEquals(2, chessGameLogic.checkForCheck(b, king, 3, 1, false));

    }

    @Test
    public void checkForWhiteKingCheckmate() throws Exception {
        King whiteKing = new King(true, 7, 7);
        Pawn pawn = new Pawn(false, 5, 5);
        Queen queen = new Queen(false, 7, 4);
        Queen queen2 = new Queen(false, 4, 7);
        board = quickSetUp(whiteKing, queen2, queen, pawn);
        assertTrue(chessGameLogic.checkForCheckmate(board, board.whitePieces, true));
    }

    @Test
    public void checkForBlackKingCheckmate() throws Exception {
        King king = new King(false, 7, 7);
        Pawn pawn = new Pawn(true, 5, 5);
        Queen queen = new Queen(true, 7, 4);
        Queen queen2 = new Queen(true, 4, 7);
        board = quickSetUp(king, pawn, queen2, queen);
        assertTrue(chessGameLogic.checkForCheckmate(board, board.blackPieces, false));
    }

    @Test
    public void checkForForcedStalemateWhiteTrappedByOwn() throws Exception {
        King king = new King(true, 0, 0);
        Pawn pawn = new Pawn(true, 0, 1);
        Pawn pawn1 = new Pawn(true, 1, 0);
        Pawn pawn2 = new Pawn(true, 1, 1);

        board = quickSetUp(king, pawn, pawn1, pawn2);

        assertTrue(chessGameLogic.checkForForcedStalemate(board, board.whitePieces, true));
    }

    @Test
    public void checkForForcedStalemateWhiteInCheck() throws Exception {
        King king = new King(true, 0, 0);
        Pawn pawn = new Pawn(true, 0, 1);
        Pawn pawn1 = new Pawn(true, 1, 0);
        Queen queen = new Queen(false,2,1);

        board = quickSetUp(king, pawn, pawn1, queen);

        assertTrue(chessGameLogic.checkForForcedStalemate(board, board.whitePieces, true));
    }

    @Test
    public void checkForForcedStalemateBlackTrappedByOwn() throws Exception {
        King king = new King(false, 7, 7);
        Pawn pawn = new Pawn(false, 7, 6);
        Pawn pawn1 = new Pawn(false, 6, 7);
        Pawn pawn2 = new Pawn(false, 6, 6);

        board = quickSetUp(king, pawn, pawn1, pawn2);
        board.flipBoard();

        assertTrue(chessGameLogic.checkForForcedStalemate(board, board.blackPieces, false));
    }

    @Test
    public void checkForForcedStalemateBlackInCheck() throws Exception {
        King king = new King(false, 7, 7);
        Pawn pawn = new Pawn(false, 7, 6);
        Pawn pawn1 = new Pawn(false, 6, 7);
        Queen queen = new Queen(true,2,6);

        board = quickSetUp(king, pawn, pawn1, queen);
        board.flipBoard();

        assertTrue(chessGameLogic.checkForForcedStalemate(board, board.blackPieces, false));
    }

    @Test
    public void gambleSuccess() {
    }

    @Test
    public void testIsValidMove() throws Exception {
        // test move is within bounds

        //create pieces
        Pawn pawn = new Pawn(true, 6, 3);
        Pawn pawn2SameColour = new Pawn(true, 3, 3);
        Pawn pawn2OppositeColour = new Pawn(false, 4, 3);
        //create board
        ChessBoard b = quickSetUp(pawn, pawn2SameColour, pawn2OppositeColour);
        //test move is within bounds of grid
        Assertions.assertTrue(chessGameLogic.isValidMove(5, 3, pawn, b));
        //test move is outside bounds of grid
        Assertions.assertFalse(chessGameLogic.isValidMove(8, 3, pawn, b));
        Assertions.assertFalse(chessGameLogic.isValidMove(5, 8, pawn, b));
        Assertions.assertFalse(chessGameLogic.isValidMove(-1, 3, pawn, b));
        Assertions.assertFalse(chessGameLogic.isValidMove(5, -1, pawn, b));
        // test move is not on a piece of the same color
        Assertions.assertFalse(chessGameLogic.isValidMove(3, 3, pawn, b));
        // test move is on a piece of the opposite color
        Assertions.assertTrue(chessGameLogic.isValidMove(4, 3, pawn, b));
    }

    @Test
    public void checkForCapture() throws Exception {
        //create pieces
        Pawn pawn = new Pawn(true, 6, 3);
        Pawn pawn2SameColour = new Pawn(true, 3, 3);
        Pawn pawn2OppositeColour = new Pawn(false, 4, 3);
        //create board
        ChessBoard b = quickSetUp(pawn, pawn2SameColour, pawn2OppositeColour);
        // test capture is on a piece of the opposite color
        Assertions.assertTrue(chessGameLogic.checkForCapture(4, 3, pawn, b));
        // test capture is on a piece of the same color
        Assertions.assertFalse(chessGameLogic.checkForCapture(3, 3, pawn, b));
    }



}