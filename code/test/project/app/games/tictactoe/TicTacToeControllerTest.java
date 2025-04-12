package project.app.games.tictactoe;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.testfx.framework.junit5.ApplicationTest;
import project.app.AbstractController;
import project.app.ChatController;
import project.app.MainMenuController;
import project.app.games.GameOverController;
import project.app.leaderboard.LeaderboardController;
import project.data.authentication.GameData;
import project.data.authentication.LogInUser;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;
import project.data.games.WinState;
import project.data.games.tictactoe.*;
import project.data.leaderboard.LeaderboardManager;
import project.data.matchmaking.Match;
import project.net.*;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeControllerTest extends ApplicationTest {
    private static TicTacToeController controller;
    private PieceType pieceX;
    static Stage stage;
    static Match match;
    static CountDownLatch latch;
    static TicTacToeGameLogic game;
    static User p1, p2;
    static ArrayList<User> players;
    static String gameId;
    static boolean turn;
    public static Thread serverThread;

    @BeforeAll
    static void beforeAll() {
        serverThread = new Thread(() -> Server.main(new String[0]));
        serverThread.start();
        while (!Client.connectToServer("127.0.0.1", Server.getServerPort())){

        }
        p2 = LogInUser.login("player2@gmail.com", "password!123");
        p2.logOut();

        p1 = LogInUser.login("player1@gmail.com", "password!123");

    }

    @BeforeEach
    void setUp() throws InterruptedException {
        // Create a latch to wait for the Platform.runLater to finish
        CountDownLatch latch = new CountDownLatch(1);
                // Create valid player list
        players = new ArrayList<>(Arrays.asList(p1, p2));

        // Valid game ID
        gameId = "TTT123";
        try {
            match = new Match(gameId, players);
        } catch (Match.GameIDExistsException e) {
            throw new RuntimeException(e);
        }
        // Run the JavaFX setup on the JavaFX Application Thread
        Platform.runLater(() -> {
            stage = new Stage();
            controller = new TicTacToeController(stage, match);
            controller.start();
            latch.countDown();  // Count down the latch when done
        });

        // Wait for the latch to count down (i.e., for Platform.runLater to finish)
        latch.await();
    }


//		user = LogInUser.login("sg@gmail.com", "Pass124!");

//
//		actualController = new AtomicReference<>();
//		actualController.set((AbstractController) stage.getScene().getUserData());
    @AfterAll
    static void logOutUsers() {
        p1.logOut();
        p2.logOut();
    }


    @Test
    public void testTTTControllerInitialization() {
        Platform.runLater(() -> {
            controller.initialize();
            if (controller.isPlayersTurn()) {
                // Check color
                assertTrue(controller.ttt.getStyle().contains("-fx-background-color: rgb(246,234,197)"));
                for (Button button : controller.buttons) {
                    // Check that buttons are not invalid
                    assertFalse(button.getStyleClass().contains("invalid"));
                }
            } else {
                assertTrue(controller.ttt.getStyle().contains("-fx-background-color: rgb(225,246,250)"), "color");
            }
        });
    }

    @Test
    void beginGameTest() {
        Platform.runLater(() -> {
            controller.beginGame();
            // buttons + gridpanes = 18 total
            assertEquals(18, controller.tttGrid.getChildren().size(), "Initialization - not 9");
            for (Node node : controller.tttGrid.getChildren()) {
                StackPane stack = (StackPane) node;
                // 2 nodes each
                assertEquals(2, stack.getChildren().size());

                // Check children are there
                boolean labelsChecked = true;
                boolean checkMiniGrid = false;
                for (Node nod : stack.getChildren()) {

                    if (nod instanceof Label && labelsChecked) labelsChecked = true;
                    if (nod instanceof GridPane) {
                        checkMiniGrid = true;
                        GridPane mini = (GridPane) ((StackPane) node).getChildren().get(1);
                        // Check it has 9 buttons
                        assertEquals(9, mini.getChildren().size(), "Each mini grid not 9 buttons");

                        for (Node b : mini.getChildren()) {
                            assertTrue(b instanceof Button);
                        }
                    }
                    assertTrue(labelsChecked);
                }
            }

        });
        assertEquals(81, controller.buttons.size());
    }


    @Test
    void playTurnTestNoWin() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            PieceType myP = controller.myPiece;
            PieceType opP = (myP.equals(PieceType.O)) ? PieceType.X : PieceType.O;
            if (!controller.isPlayersTurn()) {
                controller.moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.TOPRIGHT, opP, Position.MIDRIGHT, Position.MIDRIGHT);
                controller.playTurnFromMoveInfo();
            }
            assertTrue(controller.isPlayersTurn());

            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            controller.playTurn(Position.TOPLEFT, Position.TOP, lab);

            // After move is played, check winstate is none
            assertEquals(WinState.NONE, controller.game.getGameEndState());
            // Check that mini board is not won
            assertNull(controller.game.getBoard().getMini(Position.TOPLEFT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.TOPLEFT).getIsFull());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);

        // Switched turns
        assertFalse(controller.isPlayersTurn());
    }


    @Test
    void playTurnTestWinMini() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.myPiece = PieceType.O;
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPRIGHT, PieceType.O);

            // Check mini board's not won
            assertNull(controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.BOT).getIsFull());

            // Play move
            controller.playTurn(Position.BOT, Position.TOP, lab);

            // After move is played, check winstate is not a win
            assertEquals(WinState.NONE, controller.game.getGameEndState());
            // Check that mini board is won and not full
            assertEquals(PieceType.O, controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.BOT).getIsFull());
        });
    }
    @Test
    void playTurnTestWinGame() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            PieceType myP = controller.myPiece;
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            // win top row of bottom mini
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPLEFT, myP);
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPRIGHT, myP);
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOP, myP);
            // win diagonal of top mini
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.TOPLEFT, myP);
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.BOTRIGHT, myP);
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.MID, myP);
            // have middle row of mid mini grid full except the middle position
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPLEFT, myP);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTRIGHT, myP);

            // Check two mini boards at top and bottom are won by O
            assertEquals(myP, controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertEquals(myP, controller.game.getBoard().getMini(Position.TOP).getWinner());
            // But not mid
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());

            // Play move
            controller.playTurn(Position.MID, Position.MID, lab);

            // After move is played, check winstate is a win
            assertEquals(WinState.WIN, controller.game.getGameEndState());
            assertEquals(controller.winner.getUserID(), p1.getUserID());
            // Check that mini board is not won and not full
            assertEquals(myP, controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.BOT).getIsFull());
        });
    }


    @Test
    void playTurnTestLoseGame() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            PieceType oppPiece = PieceType.O;
            PieceType yourPiece = PieceType.X;
            if (controller.isPlayersTurn()){
                oppPiece = PieceType.X;
                yourPiece = PieceType.O;
            }
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            // win top row of bottom mini
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPLEFT, oppPiece);
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOPRIGHT, oppPiece);
            controller.game.getBoard().getMini(Position.BOT).placePiece(Position.TOP, oppPiece);
            // win diagonal of top mini
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.TOPLEFT, oppPiece);
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.BOTRIGHT, oppPiece);
            controller.game.getBoard().getMini(Position.TOP).placePiece(Position.MID, oppPiece);
            // have middle row of mid mini grid full except the middle position
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPLEFT, oppPiece);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTRIGHT, oppPiece);

            // Check two mini boards at top and bottom are won by O
            assertEquals(oppPiece, controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertEquals(oppPiece, controller.game.getBoard().getMini(Position.TOP).getWinner());
            // But not mid
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());

            // Play move
            controller.moveInfo = new TicTacToeMoveInfo(Position.MID, Position.MID, oppPiece, Position.MID, Position.TOP);
            controller.playTurnFromMoveInfo();

            // After move is played, check winstate is a win
            assertEquals(WinState.LOSE, controller.game.getGameEndState());
            assertEquals(controller.winner.getUsername(), controller.getOpponent().getUsername());
            // Check that mini board is not won and not full
            assertEquals(oppPiece, controller.game.getBoard().getMini(Position.BOT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.BOT).getIsFull());
        });
    }

    @Test
    void playTurnTestFullMini() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.myPiece = PieceType.O;
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOP, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPRIGHT, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MIDLEFT, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MID, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MIDRIGHT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.X);
            // Check mini board's not won
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.MID).getIsFull());


            // Play move
            controller.playTurn(Position.MID, Position.BOT, lab);

            // After move is played, Check that mini board is won and game is still ongoing
            assertNull(controller.winner);
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());
            assertEquals(WinState.NONE, controller.game.getGameEndState());
        });
    }

    @Test
    void playTurnTestTie() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.myPiece = PieceType.O;
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOP, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.TOPRIGHT, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MIDLEFT, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MID, PieceType.X);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.MIDRIGHT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.MID).placePiece(Position.BOTRIGHT, PieceType.X);
            // Check mini board's not won
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.MID).getIsFull());

            // Play move
            controller.playTurn(Position.MID, Position.BOT, lab);

            // After move is played, Check that mini board is won and game is still ongoing
            assertNull(controller.winner);
            assertNull(controller.game.getBoard().getMini(Position.MID).getWinner());
            assertEquals(WinState.NONE, controller.game.getGameEndState());
        });
    }

    @Test
    void playTurnAlreadyWonMini() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            // we pick TOPRIGHT mini BOTRIGHT tile positions
            // simulate a win in topright
            controller.game.getBoard().getMini(Position.TOPRIGHT).setEndState(WinState.WIN);

            // To check switchTurn
            turn = controller.isPlayersTurn();
            if (!turn) {
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPRIGHT, PieceType.X, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            } else {
                controller.playTurn(Position.TOP, Position.MIDRIGHT, new Label());
            }
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        assertNotEquals(turn, controller.isPlayersTurn());
    }

    @Test
    void updateTestReceiveWinResult() throws InterruptedException {
        // See if it goes to game over screen
        controller.myPiece = PieceType.O;

        // adapted from Fred's help/code
        AtomicReference<AbstractController> goController = new AtomicReference<>();
        assertNotNull(stage.getScene());
        goController.set((AbstractController) stage.getScene().getUserData());
        assertInstanceOf(TicTacToeController.class, goController.get());

        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.update(new Message(MessageType.END_GAME, new GameData(GameData.GameResult.WIN, "TTT123",
                    2, p2.getUserID())));
            goController.set((AbstractController) stage.getScene().getUserData());
            latch.countDown();
        });

        // Wait up to 5 seconds for Platform.runLater to complete
        assertTrue(latch.await(5, TimeUnit.SECONDS));

        assertInstanceOf(GameOverController.class, goController.get());
        assertNotEquals(controller, goController.get());
        assertEquals("WIN", ((GameOverController) goController.get()).gameResultLabel.getText());
    }

    @Test
    void updateTestReceiveLoseResult() throws InterruptedException {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();
            // See if it goes to game over screen
            controller.myPiece = PieceType.O;

            // adapted from Fred's help/code (go = game over)
            AtomicReference<AbstractController> goController = new AtomicReference<>();
            assertNotNull(stage.getScene());
            goController.set((AbstractController) stage.getScene().getUserData());
            assertInstanceOf(TicTacToeController.class, goController.get());

            CountDownLatch latch = new CountDownLatch(10);

            Platform.runLater(() -> {
                controller.update(new Message(MessageType.END_GAME, new GameData(GameData.GameResult.DEFEAT, "TTT123",
                        2, p2.getUserID())));
                goController.set((AbstractController) stage.getScene().getUserData());
                latch.countDown();
                assertInstanceOf(GameOverController.class, goController.get());
                assertNotEquals(controller, goController.get());
                assertEquals("DEFEAT", ((GameOverController) goController.get()).gameResultLabel.getText());

            });

        });
    }

    @Test
    void updateTestReceiveTieResult() throws InterruptedException {
        AtomicReference<AbstractController> goController = new AtomicReference<>();
        assertNotNull(stage.getScene());
        goController.set((AbstractController) stage.getScene().getUserData());
        CountDownLatch latch = new CountDownLatch(10);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();
            // See if it goes to game over screen
            controller.myPiece = PieceType.O;// See if it goes to game over screen

            // adapted from Fred's help/code (go = game over)
            assertInstanceOf(TicTacToeController.class, goController.get());


            Platform.runLater(() -> {
                controller.update(new Message(MessageType.END_GAME, new GameData(GameData.GameResult.DRAW, "TTT123",
                        2, match.getPlayers().get(1).getUserID())));
                goController.set((AbstractController) stage.getScene().getUserData());
                latch.countDown();
            });

        });
        latch.await(5, TimeUnit.SECONDS);
        assertNull(controller.winner);

        assertNotEquals(controller, goController.get());
        assertEquals("DRAW", ((GameOverController) goController.get()).gameResultLabel.getText());
    }
    @Test
    void updateGameTestTie() throws InterruptedException, Match.InvalidStateException {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<AbstractController> goController = new AtomicReference<>();

        Platform.runLater(() -> {
            assertNotNull(stage.getScene());
            controller.initialize();
            controller.beginGame();

            PieceType myP = null;
            PieceType opP = null;
            if (controller.isPlayersTurn()) {
                myP = PieceType.O;
                opP = PieceType.X;
                try {
                    controller.getMatch().completeMatch("");
                } catch (Match.InvalidStateException e) {

                }

            } else {
                myP = PieceType.X;
                opP = PieceType.O;
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPLEFT, PieceType.X, Position.TOPLEFT, Position.TOPLEFT);
                controller.playTurnFromMoveInfo();
            }
            try {
                controller.getMatch().completeMatch("");
            } catch (Match.InvalidStateException e) {

            }

            goController.set((AbstractController) stage.getScene().getUserData());

            // Tie
            assertNull(controller.winner);
            // adapted from Fred's help/code (go = game over)
            assertInstanceOf(TicTacToeController.class, goController.get());
        });
        latch.await(10, TimeUnit.SECONDS);


        assertNotEquals(controller, goController.get());
        assertEquals("DRAW", ((GameOverController) goController.get()).gameResultLabel.getText());
    }

    @Test
    void updateFromNetTie() throws InterruptedException {
        AtomicReference<AbstractController> goController = new AtomicReference<>();
        assertNotNull(stage.getScene());
        goController.set((AbstractController) stage.getScene().getUserData());
        CountDownLatch latch = new CountDownLatch(10);

        Platform.runLater(() -> {
            controller.update(new Message(MessageType.END_GAME, new GameData(GameData.GameResult.DRAW, "TTT123",
                    2, null)));
            goController.set((AbstractController) stage.getScene().getUserData());
            latch.countDown();
        });
        latch.await(10, TimeUnit.SECONDS);
        // Tie
        assertNull(controller.winner);
        assertNotEquals(controller, goController.get());
        assertEquals("DRAW", ((GameOverController) goController.get()).gameResultLabel.getText());

    }

    @Test
    void playTurnFromMoveInfoToFullTest() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.myPiece = PieceType.O;
            // Play in top left, top button
            Label lab = new Label(); // tentative to check
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.TOPLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.TOPRIGHT, PieceType.O);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.BOTLEFT, PieceType.X);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.MID, PieceType.X);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.MIDLEFT, PieceType.O);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.MIDRIGHT, PieceType.O);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.BOTRIGHT, PieceType.X);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.BOT, PieceType.O);
            controller.game.getBoard().getMini(Position.TOPLEFT).placePiece(Position.TOP, PieceType.X);

            // Check mini board's not won but full
            assertNull(controller.game.getBoard().getMini(Position.TOPLEFT).getWinner());
            assertTrue(controller.game.getBoard().getMini(Position.TOPLEFT).getIsFull());

            // receive move info
            controller.update(new Message(MessageType.RECEIVE_MOVE, new TicTacToeMoveInfo(
                    Position.TOPLEFT, Position.TOPRIGHT, PieceType.X, Position.TOPLEFT, Position.BOTRIGHT)
            ));

            // Check if TOPLEFT is invalid
            assertFalse(controller.validMinis.contains(Position.TOPLEFT));
        });
    }

    @Test
    void clickOnButtonTurnSwitchingTest() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            PieceType myPiece = controller.myPiece;
            if (controller.isPlayersTurn()) {
                assertEquals("Your turn!", controller.errorLabel.getText(), "your turn");
                // play a move
                controller.playTurn(Position.BOTRIGHT, Position.MIDLEFT, new Label());
            } else {
                assertEquals("Opponent's turn!", controller.errorLabel.getText(), "opp's turn");
            }

            // get opponent's move
            controller.moveInfo = new TicTacToeMoveInfo(Position.MIDLEFT, Position.TOP, PieceType.X, Position.TOPLEFT, Position.TOPLEFT);
            controller.playTurnFromMoveInfo();
            latch.countDown();
        });

        latch.await(5, TimeUnit.SECONDS);

        assertEquals("Your turn!", controller.errorLabel.getText(), "1");

        Platform.runLater(() -> {
            Button button1 = controller.buttons.get(12);
            button1.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));

            assertEquals("Opponent's turn!", controller.errorLabel.getText(), "opp turn");
            latch.countDown();
        });

        latch.await(5, TimeUnit.SECONDS);


    }


    @Test
    void clickOnButtonTestHandlesNotYourTurn() throws InterruptedException {
        // I used ChatGPT to find how to test for MouseEvent button clicks and referred to it
        // to write these tests
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            // Make it opponent's turn
            if (controller.isPlayersTurn()) {
                controller.playTurn(Position.BOTRIGHT, Position.MIDLEFT, new Label());
           }
            Button button = controller.buttons.get(0);

            // click when not in turn
            button.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));

            latch.countDown();
        });

        assertTrue(latch.await(5, TimeUnit.SECONDS));
        assertEquals("Opponent's turn!", controller.errorLabel.getText());
    }



    @Test
    void clickOnButtonTestHandlesAlreadyTaken() throws InterruptedException{
        // I used ChatGPT to find how to test for MouseEvent button clicks and referred to it
        // to write these tests
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {

            controller.initialize();
            controller.beginGame();
            Button button = controller.buttons.get(2); /// top left top right

            if (controller.isPlayersTurn()) {
                // Play turn
                button.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                        0, 0, 0, MouseButton.PRIMARY, 1,
                        true, true, true, true, true, true, true, true, true, true, null));
                // opponent plays
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPRIGHT, Position.TOPLEFT, PieceType.X, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            } else {
                // Opponent plays move
                Button button2 = controller.buttons.get(2);
                controller.moveInfo = new TicTacToeMoveInfo(Position.MID, Position.TOPLEFT, PieceType.X, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
                // Play turn
                button2.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                        0, 0, 0, MouseButton.PRIMARY, 1,
                        true, true, true, true, true, true, true, true, true, true, null));
                // opponent plays
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPRIGHT, Position.TOPLEFT, PieceType.X, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            }
            // Play turn
            button.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));

            latch.countDown();
        });

        assertTrue(latch.await(5, TimeUnit.SECONDS));
        assertEquals("Tile is already taken.", controller.errorLabel.getText());
    }

    @Test
    void clickOnButtonTestHandlesInvalidAndSwapping() throws InterruptedException {
        // I used ChatGPT to find how to test for MouseEvent button clicks and referred to it
        // to write these tests
        CountDownLatch latch = new CountDownLatch(1);
        Button button = controller.buttons.get(2);
        Button button2 = controller.buttons.get(3);
        Button button3 = controller.buttons.get(9);
        Button button4 = controller.buttons.get(23);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();
            if (controller.isPlayersTurn()) {

                button3.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                        0, 0, 0, MouseButton.PRIMARY, 1,
                        true, true, true, true, true, true, true, true, true, true, null));
                // Opponent plays
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPLEFT, PieceType.O, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            } else {
                // Opponent plays
                controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPLEFT, PieceType.O, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            }
            // Player clicks button not in TOPLEFT
            button4.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));

            latch.countDown();
        });

        assertTrue(latch.await(5, TimeUnit.SECONDS));
        assertTrue(button4.getStyleClass().contains("invalid"));
        assertEquals("Invalid move.", controller.errorLabel.getText());
    }

    @Test
    void clickOnButtonHandlesSwapping() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();
            Button button = controller.buttons.get(5);

            button.getStyleClass().add("swapping");
            if (!controller.isPlayersTurn()) {
                // Opponent plays a turn
                controller.moveInfo = new TicTacToeMoveInfo(Position.BOTRIGHT, Position.TOPLEFT, PieceType.O, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
            }
            button.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));
        });
        latch.await(5, TimeUnit.SECONDS);
        assertEquals("Opponent's turn!", controller.errorLabel.getText());
    }

    @Test
    void clickOnButtonFullTest() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.myPiece = PieceType.O;
            System.out.println(controller.buttons.get(0).getLayoutX());
            System.out.println(controller.buttons.get(0).getLayoutY());
            controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPLEFT, PieceType.X, Position.TOPLEFT, Position.TOPLEFT);

            //Play turn from move info
            controller.playTurnFromMoveInfo();

            Button but = controller.buttons.get(0);
            assertFalse(but.getStyleClass().contains("taken"));
            // mimic click
            clickOn(but);
        });
    }

    @Test
    void clickOnButtonOppTurnTest() throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(1);

        // Get button
        Button but = controller.buttons.get(0);

        Platform.runLater(()  -> {
            controller.initialize();
            controller.beginGame();
            PieceType opP = (controller.myPiece.equals(PieceType.X) ? PieceType.O : PieceType.X);
            if (!controller.isPlayersTurn()) {
                turn = false;
                clickOn(but);
                assertEquals("Opponent's turn!", controller.errorLabel.getText());
                controller.moveInfo = new TicTacToeMoveInfo(Position.BOTRIGHT, Position.TOPLEFT, opP, Position.MID, Position.MID);
                controller.playTurnFromMoveInfo();
                latch.countDown();
            }
            // our turn now
            assertEquals("Your turn!", controller.errorLabel.getText());
            assertTrue(controller.isPlayersTurn());
        });
        latch.await(5, TimeUnit.SECONDS);

        Platform.runLater(()  -> {
            // mimic click
            but.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));
            // mimic click again
            latch.countDown();
        });
        // Wait
        assertTrue(latch.await(10, TimeUnit.SECONDS));



        // click on the taken button now
        Platform.runLater(()  -> {
            // Make opponent play a turn
            controller.moveInfo = new TicTacToeMoveInfo(Position.TOPLEFT, Position.TOPRIGHT, PieceType.X, Position.TOPLEFT, Position.TOPLEFT);
            controller.playTurnFromMoveInfo();
            // mimic click
            but.fireEvent(new MouseEvent(MouseEvent.MOUSE_RELEASED, 0,
                    0, 0, 0, MouseButton.PRIMARY, 1,
                    true, true, true, true, true, true, true, true, true, true, null));
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);

    }

    @Test
    void playTurnFromMoveInfoFullLoseTest() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            PieceType myP = controller.myPiece.equals(PieceType.X) ? PieceType.O : PieceType.X;
            PieceType oppP = controller.myPiece.equals(PieceType.O) ? PieceType.X : PieceType.O;

            TicTacToeGameLogic gameL = new TicTacToeGameLogic(PieceType.X);
            // update the game's board
            TicTacToeMoveInfo moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.TOPRIGHT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.BOTLEFT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.MID,oppP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.MIDLEFT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.MIDRIGHT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.BOTRIGHT,oppP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.BOT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.TOP,oppP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);
            moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.TOPLEFT,myP, Position.TOPLEFT, Position.TOPLEFT);
            gameL.updateBoard(moveInfo);

            // Set up in controller
            Label lab = new Label(); // tentative to check
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.TOPRIGHT,myP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.BOTLEFT,myP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.MID,oppP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.MIDLEFT,myP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.MIDRIGHT,myP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.BOTRIGHT,oppP);
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.BOT,myP);

            // Check mini board's not won and not full
            assertEquals(gameL.getBoard().getMini(Position.MIDRIGHT).getWinner(), controller.game.getBoard().getMini(Position.MIDRIGHT).getWinner());
            assertFalse(controller.game.getBoard().getMini(Position.MIDRIGHT).getIsFull());

            // Play in top left, top button
            controller.moveInfo = new TicTacToeMoveInfo(Position.MIDRIGHT, Position.TOPLEFT,myP, Position.MIDRIGHT, Position.MIDRIGHT);
            controller.playTurnFromMoveInfo();
            controller.game.getBoard().getMini(Position.MIDRIGHT).placePiece(Position.TOP,oppP);

            // Check mini board's now won and full
            assertEquals(oppP, controller.game.getBoard().getMini(Position.MIDRIGHT).getWinner());
            assertTrue(controller.game.getBoard().getMini(Position.MIDRIGHT).getIsFull());

            // Check status with the board
            assertEquals(gameL.getBoard().getMini(Position.MIDRIGHT).getWinner(), controller.game.getBoard().getMini(Position.MIDRIGHT).getWinner());
            assertEquals(gameL.getBoard().getMini(Position.MIDRIGHT).getIsFull(), controller.game.getBoard().getMini(Position.MIDRIGHT).getIsFull());
            assertEquals(gameL.getBoard().getMini(Position.MIDRIGHT).getEndState(), controller.game.getBoard().getMini(Position.MIDRIGHT).getEndState());
        });
    }

    @Test
    void onSwapClickedTest() {
        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();
            if (!controller.isPlayersTurn()) {
                controller.switchTurn();
            }
            controller.swapId1 = Position.TOPLEFT;
            controller.swapId2 = Position.TOP;
            controller.swapPos1 = Position.TOPLEFT;
            controller.swapPos2 = Position.TOP;
            controller.swapGrid1 = controller.miniPosToGrid.get(Position.TOPLEFT);
            controller.swapGrid2 = controller.miniPosToGrid.get(Position.TOP);

            controller.onSwapClicked();

            assertEquals(controller.errorLabel.getText(), "Opponent's turn!");
            assertEquals(controller.swapButton.getText(), "Swap mini board with ...");
            assertFalse(controller.isPlayersTurn());
        });
    }

    @Test
    void onHelpTest() {
        // Test that it pops up
        interact(() -> controller.onHelpClicked());
    }

    @Test
    void showMessageTest() {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            controller.initialize();
            controller.beginGame();

            controller.showMessage("test1", "red");
            assertEquals("message-red", controller.errorLabel.getId(), "id1");
            assertEquals("test1", controller.errorLabel.getText(), "text1");

            controller.showMessage("test2", "green");
            assertEquals("message-green", controller.errorLabel.getId(), "id2");
            assertEquals("test2", controller.errorLabel.getText(), "text2");


            controller.showMessage("test3", "purple");
            assertEquals("message-purple", controller.errorLabel.getId(), "id3");
            assertEquals("test3", controller.errorLabel.getText(), "text3");
            latch.countDown();
        });

    }
}