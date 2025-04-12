package project.data.games.chess;


import io.grpc.xds.shaded.io.envoyproxy.envoy.admin.v3.EcdsConfigDump;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import org.junit.jupiter.api.*;
import project.data.games.chess.*;
import project.data.matchmaking.Match;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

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
        if (Platform.isFxApplicationThread()) {
            return; // JavaFX is already initialized
        }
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
    public void testInitializePieces() throws Exception {
        // test initialize pieces
        ChessBoard b = quickSetUp();
        b.initializePieces();
        // test that all pieces are initialized
        for(int i = 0; i < 8; i++){
            Assertions.assertNotEquals(null, b.getBoard().get(1).get(i).getPiece());
            Assertions.assertNotEquals(null, b.getBoard().get(6).get(i).getPiece());
            Assertions.assertNotEquals(null, b.getBoard().get(0).get(i).getPiece());
            Assertions.assertNotEquals(null, b.getBoard().get(7).get(i).getPiece());
        }


    }

    @Test
    public void testMouseClickEventWhiteNormal() throws Exception {
        // Set up the board with a piece
        Piece pawn = new Pawn(true, 6, 0);
        ChessBoard b = quickSetUp(pawn);

        // Get the tile where the pawn is located
        ChessTile tile = b.getBoard().get(6).get(0);

        // Get the tile where we want to move the pawn
        ChessTile targetTile = b.getBoard().get(5).get(0);

        // Create a CountDownLatch to wait for UI updates
        CountDownLatch latch1 = new CountDownLatch(1);

        // Fire the event on the tile to select the piece
        Platform.runLater(() -> {
            tile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch1.countDown();
        });
        assertTrue(latch1.await(5, TimeUnit.SECONDS));

        CountDownLatch latch2 = new CountDownLatch(1);
        // Fire the event on the target tile to move the piece
        Platform.runLater(() -> {
            targetTile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch2.countDown();
        });

        // Wait for the events to complete
        assertTrue(latch1.await(5, TimeUnit.SECONDS));

        //check if the pawn is now in the target tile
        Assertions.assertNotNull(targetTile.getPiece());
        Assertions.assertEquals(targetTile.getPiece(), pawn);
    }

    @Test
    public void testMouseClickEventBlackNormal() throws Exception {
        // Set up the board with a piece
        Piece pawn = new Pawn(false, 6, 0);
        ChessBoard b = quickSetUp(pawn);
        b.whiteTurn = false;
        // Get the tile where the pawn is located
        ChessTile tile = b.getBoard().get(6).get(0);

        // Get the tile where we want to move the pawn
        ChessTile targetTile = b.getBoard().get(5).get(0);

        // Create a CountDownLatch to wait for UI updates
        CountDownLatch latch = new CountDownLatch(2);

        // Fire the event on the tile to select the piece
        Platform.runLater(() -> {
            tile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });

        // Fire the event on the target tile to move the piece
        Platform.runLater(() -> {
            targetTile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });

        // Wait for the events to complete
        latch.await();

        //check if the pawn is now in the target tile
        Assertions.assertNotNull(targetTile.getPiece());
        Assertions.assertEquals(targetTile.getPiece(), pawn);
    }

    @Test
    public void testMouseClickEventWhiteCheck() throws Exception{
        // Set up the board with a piece
        Piece pawn = new Pawn(true, 6, 0);
        King king = new King(false,4,1);
        ChessBoard b = quickSetUp(pawn,king);
        b.whiteTurn = true;
        //add black king to black pieces list
        b.blackPieces.add(king);
        // Get the tile where the pawn is located
        ChessTile tile = b.getBoard().get(6).get(0);

        // Get the tile where we want to move the pawn
        ChessTile targetTile = b.getBoard().get(5).get(0);

        // Create a CountDownLatch to wait for UI updates
        CountDownLatch latch = new CountDownLatch(2);


        // Redirect System.out to capture output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Fire the event on the tile to select the piece
        Platform.runLater(() -> {
            tile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });

        // Fire the event on the target tile to move the piece
        Platform.runLater(() -> {
            targetTile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });

        // Wait for the events to complete
        latch.await();

        //test that checkStatus: 2 was printed to console as out stream at some point
        Assertions.assertTrue(outContent.toString().contains("checkStatus: 2"));


    }

    @Test void testMouseClickEventBlackCheck() throws Exception {
        // Set up the board with a piece
        Piece pawn = new Pawn(false, 6, 0);
        King king = new King(true, 4, 1);
        ChessBoard b = quickSetUp(pawn, king);
        b.whiteTurn = false;
        //add black king to black pieces list
        b.whitePieces.add(king);
        // Get the tile where the pawn is located
        ChessTile tile = b.getBoard().get(6).get(0);

        // Get the tile where we want to move the pawn
        ChessTile targetTile = b.getBoard().get(5).get(0);

        // Create a CountDownLatch to wait for UI updates
        CountDownLatch latch = new CountDownLatch(2);
        // Redirect System.out to capture output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        // Fire the event on the tile to select the piece
        Platform.runLater(() -> {
            tile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });
        // Fire the event on the target tile to move the piece
        Platform.runLater(() -> {
            targetTile.fireEvent(new MouseEvent(
                    MouseEvent.MOUSE_CLICKED,
                    0, 0, 0, 0,
                    MouseButton.PRIMARY,
                    1,
                    true, true, true, true,
                    true, true, true, true,
                    true, true, null
            ));
            latch.countDown();
        });
        // Wait for the events to complete
        latch.await();
        //test that checkStatus: 1 was printed to console as out stream at some point
        Assertions.assertTrue(outContent.toString().contains("checkStatus: 1"));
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

    @Test void receiveMoveCapture() throws Exception {
        // test receive move capture
        Piece pawn = new Pawn(true, 0, 0);
        Piece pawn2 = new Pawn(false, 1, 1);
        ChessBoard b = quickSetUp(pawn, pawn2);
        ChessBoard.ChessMove move = new ChessBoard.ChessMove(0,0,1,1,true,false,PieceType.PAWN);
        b.flipBoard(); // simulates white player making move
        b.receiveMove(move); // black player receives move
        b.flipBoard(); // simulates black moving so now it is back to whites turn
        Assertions.assertNotNull(b.getBoard().get(1).get(1).getPiece());
        Assertions.assertEquals(b.capturedBlackPieces.get(0), pawn2);
    }


    @Test void receiveMovePromotion() throws Exception {
        // test receive move promotion
        Piece pawn = new Pawn(true, 1, 0);
        ChessBoard b = quickSetUp(pawn);
        ChessBoard.ChessMove move = new ChessBoard.ChessMove(1,0,0,0,false,true,PieceType.QUEEN);
        b.flipBoard(); // simulates white player making move
        b.receiveMove(move); // black player receives move
        b.flipBoard(); // simulates black moving so now it is back to whites turn
        //check that the pawn is now a queen in correct location
        Assertions.assertNotNull(b.getBoard().get(0).get(0).getPiece());
        Assertions.assertEquals(b.getBoard().get(0).get(0).getPiece().getType(), PieceType.QUEEN);
    }

    @Test void testUpdateHighlight() throws Exception {
        // test update highlight
        Piece king = new King(true, 0, 0);
        ChessBoard b = quickSetUp(king);
        // add king to white pieces
        b.whitePieces.add(king);
        b.updateHighlightingAfterMove(true);
        Assertions.assertNotNull(b.getBoard().get(0).get(0).overlay);
    }

    @Test void testUpdateHighlightBlackKing() throws Exception {
        // test update highlight
        Piece king = new King(false, 0, 0);
        ChessBoard b = quickSetUp(king);
        // add king to black pieces
        b.blackPieces.add(king);
        b.whitePlayer = false;
        b.updateHighlightingAfterMove(true);
        Assertions.assertNotNull(b.getBoard().get(0).get(0).overlay);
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