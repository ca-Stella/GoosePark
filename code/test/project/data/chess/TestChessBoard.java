package project.data.chess;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.*;
import project.data.games.chess.*;
import project.data.matchmaking.Match;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

public class TestChessBoard{
    @FXML
    GridPane grid;
    Match match;
    GridPane topGrid;
    GridPane bottomGrid;
    Button gamblePawn;
    Label counter;
    ChessGameLogic chessGameLogic;
    private boolean forcedGambleOutcome;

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

    @BeforeAll
    public static void initJFX() throws InterruptedException {
        // Only run Platform.startup once.
        final CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(() -> {
            // no-op
            latch.countDown();
        });
        latch.await();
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

    @Test

    public void testMovePieceToOpen() throws Exception {
        // test move piece
        Piece pawn = new Pawn(true, 0, 0);
        ChessBoard b = quickSetUp(pawn);
        b.movePiece(1,1,pawn );
        b.flipBoard();
        Assertions.assertNotNull(b.getBoard().get(1).get(1).getPiece());
        //test piece was removed from old location
        Assertions.assertNull(b.getBoard().get(0).get(0).getPiece());
    }

    @Test
    public void testMovePieceCastle() throws Exception {
        // test move piece
        Piece king = new King(true, 7, 4);
        Piece rook = new Rook(true, 7, 7);
        ChessBoard b = quickSetUp(king, rook);
        b.movePiece(7,6,king );
        b.flipBoard();
        //test king moved
        Assertions.assertNotNull(b.getBoard().get(7).get(6).getPiece());
        //test rook moved
        Assertions.assertNotNull(b.getBoard().get(7).get(5).getPiece());
    }

    @Test void testCaptureAddedToListMovePiece() throws Exception {
        // test move piece
        Piece pawn = new Pawn(true, 0, 0);
        Piece pawn2 = new Pawn(false, 1, 1);
        ChessBoard b = quickSetUp(pawn, pawn2);
        b.confirmPiece = true;
        b.movePiece(1,1,pawn );
        b.flipBoard();
        Assertions.assertNotNull(b.capturedBlackPieces.get(0));
    }

    @Test void testSetBoard() throws Exception {
        // test set board
        Piece pawn = new Pawn(true, 0, 0);
        Piece pawn2 = new Pawn(false, 1, 1);
        ChessBoard b = quickSetUp(pawn, pawn2);

        // now make another arraylist of arraylist of chess tiles
        ArrayList<ArrayList<ChessTile>> newBoard = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            ArrayList<ChessTile> row = new ArrayList<>();
            for (int j = 0; j < 8; j++) {
                ChessTile tile = new ChessTile(i, j);
                row.add(tile);
            }
            newBoard.add(row);
        }
        //add a piece to the new board
        Piece newPiece = new Pawn(true, 3, 3);
        newBoard.get(3).get(3).setPiece(newPiece);
        // set the new board
        b.setBoard(newBoard);
        // test that the new board is set and old pieces are now null
        Assertions.assertNull(b.getBoard().get(0).get(0).getPiece());
        Assertions.assertNull(b.getBoard().get(1).get(1).getPiece());

        // test that the new piece is set
        Assertions.assertNotNull(b.getBoard().get(3).get(3).getPiece());
    }

    @Test void testFlipBoardToBlack() throws Exception {
        // test flip board to black
        Piece pawn = new Pawn(true, 7, 7);
        Piece pawn2 = new Pawn(false, 6, 6);
        ChessBoard b = quickSetUp(pawn, pawn2);
        b.flipBoard();
        Assertions.assertNotNull(b.getBoard().get(0).get(0).getPiece());
        Assertions.assertNotNull(b.getBoard().get(1).get(1).getPiece());
    }

    @Test void testFlipBoardToWhite() throws Exception {
        // test flip board to white
        Piece pawn = new Pawn(true, 0, 0);
        Piece pawn2 = new Pawn(false, 1, 1);
        ChessBoard b = quickSetUp(pawn, pawn2);
        b.flipBoard();
        Assertions.assertNotNull(b.getBoard().get(7).get(7).getPiece());
        Assertions.assertNotNull(b.getBoard().get(6).get(6).getPiece());
    }

    @Test void receiveMoveNormal() throws Exception {
        // test receive move normal
        Piece pawn = new Pawn(true, 0, 0);
        ChessBoard b = quickSetUp(pawn);
        ChessBoard.ChessMove move = new ChessBoard.ChessMove(0,0,1,0,false,false,PieceType.PAWN);
        b.flipBoard(); // simulates white player making move
        b.receiveMove(move); // black player receives move
        b.flipBoard(); // simulates black moving so now it is back to whites turn
        Assertions.assertNotNull(b.getBoard().get(1).get(0).getPiece());


    }
    @Test void gamblePawnFalse() throws Exception {
        Piece pawn = new Pawn(true, 0, 0);
        ChessBoard b = quickSetUp(pawn);
        chessGameLogic = new ChessGameLogic(b, 0.0);
        b.gamblePawn(pawn);
        assertNull(b.getBoard().get(0).get(0).getPiece());
    }

    @Test void gamblePawnTrue() throws Exception {
        Piece pawn = new Pawn(true, 0, 0);
        ChessBoard b = quickSetUp(pawn);
        chessGameLogic = new ChessGameLogic(b, 1.0);
        b.gamblePawn(pawn);
    }

}