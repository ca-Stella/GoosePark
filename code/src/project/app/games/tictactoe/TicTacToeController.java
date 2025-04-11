package project.app.games.tictactoe;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.effect.InnerShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;
import javafx.stage.Popup;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.Database;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.games.WinState;
import project.data.games.tictactoe.*;
import project.net.*;
import project.data.matchmaking.Match;
import javafx.scene.control.Button;

import java.util.*;
import java.util.stream.Collectors;



public class TicTacToeController extends AbstractGameController {
    @FXML private AnchorPane ttt;
    @FXML private GridPane tttGrid;
    private Position swapPos1;
    private Position swapPos2;
    private StackPane swapGrid1;
    private Position swapId1;
    private Position swapId2;
    private StackPane swapGrid2;
    public Button swapButton;
    private TicTacToeGameLogic game;
    private PieceType myPiece;
    @FXML private Label errorLabel;
    private HashMap<Position, Position> miniIdToPos;
    private HashMap<Position, StackPane> miniPosToGrid;
    private ArrayList<Button> buttons;
    private ArrayList<Position> validMinis;
    private Match match;
    private TicTacToeMoveInfo moveInfo;
    private boolean swapping;

	public TicTacToeController(Stage stage, Match match) {
		super(stage, "tictactoe.fxml", match);
        this.match = match;
        Client.addObserver(this);
        myPiece = (Client.getUser().getUserID().equals(match.getStartingPlayer().getUserID())) ? PieceType.O : PieceType.X;
        game = new TicTacToeGameLogic(myPiece);
        miniIdToPos = new HashMap<>();
        miniPosToGrid = new HashMap<>();
        buttons = new ArrayList<>();
        validMinis = new ArrayList<>();
        swapping = false;
    }

    @Override
    protected void initialize() {
        if (isPlayersTurn()) {
            showMessage("Your turn!", "green");
            ttt.setStyle("-fx-background-color: rgb(246,234,197)");
//        if (Client.getUser().getUserID().equals(this.match.getStartingPlayer().getUserID())) {
            System.out.println("client get user: " + Client.getUser());
            System.out.println("client get user id: " + Client.getUser().getUserID());
            System.out.println("get starting player: " + this.match.getStartingPlayer());
            System.out.println("get starting player id: " + this.match.getStartingPlayer().getUserID());
            disableAllButtons(false);
        } else { 
            disableAllButtons(true);
            showMessage("Opponent's turn!", "purple");
            ttt.setStyle("-fx-background-color: rgb(225,246,250)");
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Set up the stack pane to place at (i, j) position in main grid
                StackPane stack = new StackPane();
                stack.setStyle("-fx-background-color: white");
                stack.setPrefWidth(128);
                stack.setPrefHeight(128);

                // Create label to update border when needed
                Label label = new Label("");
                label.setPrefHeight(128);
                label.setPrefWidth(128);
                label.setTextAlignment(TextAlignment.CENTER);
                label.setFont(new Font(30));
                label.setStyle("-fx-background-color: white");

                // Make the mini grid pane that will be placed at (i, j) of main grid
                GridPane miniGrid = new GridPane();
                miniGrid.getStyleClass().add("mini-grid");
                miniGrid.setPrefWidth(116);
                miniGrid.setPrefHeight(116);
                miniGrid.setPadding(new Insets(2, 2, 2, 2));
                StackPane.setMargin(miniGrid, new Insets(6, 6, 6, 6));

                int miniIdIndex = i * 3 + j; // Index of the mini grid (ID)

                miniGrid.setBackground(Background.EMPTY);

                // Add the grid pane and the label to the stack pane
                stack.getChildren().add(label);
                stack.getChildren().add(miniGrid);

                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        // For each (k, l) cell in the mini grid, create button
                        Button button = new Button();
                        button.setPrefWidth(36);
                        button.setPrefHeight(36);
                        button.getStyleClass().add("grid-buttons");
                        // Add button to the mini grid
                        miniGrid.add(button, l, k);
                        // Add button to buttons arraylist
                        if (!isPlayersTurn()) {
                            button.getStyleClass().add("oppturn");
                        }
                        buttons.add(button);

                        int butIdIndex = k * 3 + l;
                        button.setOnMouseReleased(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {
                                if (!isPlayersTurn()) {
                                    showMessage("Nop - not your turn", "red");
                                } else if (button.getStyleClass().contains("taken")) {
                                    // If the button is disabled (but not all buttons are), button is taken by a player.
                                    // Show error message
                                    showMessage("Nop - already taken", "red");
                                } else if (button.getStyleClass().contains("swapping")) {
                                    showMessage("Nop - swapping", "red");
                                } else if (button.getStyleClass().contains("invalid")) {
                                    showMessage("Nop - invalid", "red");
                                }else {
                                    // Else, button is available, so play move

                                    // First, clear error message
                                    showMessage("You made your move >:)", "green");

                                    // Set text of the button
                                    button.setText(myPiece.toString());

                                    // Simply disable button, set button as taken and style button accordingly
                                    button.getStyleClass().addAll("taken", myPiece.toString());

                                    // Play turn in game
                                    playTurn(Position.indToPos(miniIdIndex), Position.indToPos(butIdIndex), label);
                                }
                            }
                        });
                    }
                }
                // Put the position in as ID and current position in dictionary
                miniIdToPos.put(Position.indToPos(miniIdIndex), Position.indToPos(i * 3 + j));
                // Add the stack pane into tttGrid
                tttGrid.add(stack, j, i);
                // Put the current position and stack pane in dictionary
                miniPosToGrid.put(Position.indToPos(miniIdIndex), stack);
            }
        }


    }

    /**
     * Plays player's turn based on information provided to the GUI (after button click).
     *
     * @param miniIdPos Position (ID) of mini grid in grid
     * @param tilePos Position of tile in mini grid
     * @param label Label of grid to update
     */
    protected void playTurn(Position miniIdPos, Position tilePos, Label label) {

        // Make moveInfo with swap as default (none)
        moveInfo = new TicTacToeMoveInfo(miniIdPos, tilePos, myPiece, miniIdPos, miniIdPos);
        // Set swap id 1 to be the mini board that was played in
        swapId1 = miniIdPos;

        // Check if mini board has been won before this round
        // If it has been won before, don't check for whether this leads to a mini-board win (do nothing)
        if (game.getBoard().getMini(miniIdPos).getEndState() == WinState.NONE) {
            // If mini board has not been taken before, check if it is taken now
            boolean mustSwap = game.willMiniWin(miniIdPos, tilePos, myPiece);
            // If swap is to occur, get swapping board's ID position call swap in GameLogic and in Controller
            if (mustSwap) {
                // If mini board is now won (i.e., this is the wining move for the mini board), add styling
                label.getStyleClass().add("won-" + myPiece.toString());
                //TODO CHECK GAME WIN?

                // Set text
                showMessage("Swapping...", "purple");
                // Trigger swap
                triggerSwap();

                // TODO CHECK GAME WIN?
                /// Update TTTMoveInfo's board swap ID
//                moveInfo.setBoard2(swapPos2);
            } else {
                Client.sendMove(moveInfo);
                switchTurn();
            }
        } else {
            Client.sendMove(moveInfo);
            switchTurn();
        }
        updateGame();
    }

    protected void updateGame() {
        // Send moveInfo to game
        game.updateBoard(moveInfo);
        if (game.getGameEndState() == WinState.NONE) {
            // Get valid mini's from game
            validMinis = game.getBoard().getValidMinis();

            // Enable all valid buttons
//            enableValidButtons();
//
//            // end turn
//            switchTurn();
        } else {
            // end game based on win state
            if (game.getGameEndState() == WinState.WIN) {
                endGame(game.getGameEndState() == WinState.WIN ? Client.getUser() : getOpponent());
            } else if (game.getGameEndState() == WinState.LOSE) {
                endGame(moveInfo.getPiece() == myPiece ? getOpponent() : Client.getUser());
            } else {
                // Tie
                endGame(null);
            }
        }
//        myPiece = (myPiece == PieceType.X ? PieceType.O : PieceType.X);
        swapping = false;

//        System.out.println(game.getBoard());
    }



    @Override
    public void update(Message message){
        super.update(message);
        if (message.type == MessageType.RECEIVE_MOVE){
            moveInfo = (TicTacToeMoveInfo) message.data;
            if (moveInfo.getPiece() != myPiece) {
                playTurnFromMoveInfo();
                enableValidButtons();
            }
        } else if (message.type == MessageType.END_GAME) {
//            User winner = Database.readUserFromDBWithUID(((ArrayList<String>) message.data).get(1));
            GameData gameData = (GameData) message.data;
            if (gameData.getGameResult() == null) {
                endGame(null);
                System.out.println("\tENDGAME - tie");
            } else if (gameData.getGameResult() == GameData.GameResult.WIN) {
                endGame(Client.getUser());
                System.out.println("\tENDGAME - win");
            } else if (gameData.getGameResult() == GameData.GameResult.DEFEAT) {
                endGame(this.getOpponent());
                System.out.println("\tENDGAME - lose");
            } else {
                endGame(null);
                System.out.println("\tENDGAME - tie");
            }
        }
//        disableAllButtons(false);
    }


    /**
     * Plays a turn based on TicTacToeMoveInfo
     *
     */

    protected void playTurnFromMoveInfo() {
        // Get information from move
        Position miniId = moveInfo.getBoardIndex();
        Position buttonPos = moveInfo.getMiniBoardIndex();
        PieceType pieceType = moveInfo.getPiece();
        swapId1 = moveInfo.getBoard1();
        swapId2 = moveInfo.getBoard2();
        swapPos1 = miniIdToPos.get(swapId1);
        swapPos2 = miniIdToPos.get(swapId2);
        swapGrid1 = miniPosToGrid.get(swapPos1);
        swapGrid2 = miniPosToGrid.get(swapPos2);

        // Get label
        Label label = (Label)  miniPosToGrid.get(miniIdToPos.get(miniId)).getChildren().get(0);

        // If there is a swap to be made, trigger swap
        swapping = false;
        if (swapId1 != swapId2) {

            System.out.println("swap swap!! ");
            swapping = true;
            showMessage("Opponent swapped: " + swapId1.toString() +
                    " & " + swapId2.toString(), "purple");
            // If mini board is now won (i.e., this is the wining move for the mini board), add styling
            // Get the pane and add the highlight/styles
            swapGrid1.getStyleClass().add("grid-1");
            swapGrid2.getStyleClass().add("grid-2");

            swap();

            label.getStyleClass().add("won-" + pieceType.toString());
        }

        // Set the text and update button as played
        Button button = (Button) ((GridPane) miniPosToGrid.get(miniIdToPos.get(miniId)).getChildren()
                .get(1)).getChildren().get(buttonPos.getInd());
        button.setText(pieceType.toString());


        // Simply disable button, set button as taken and style button accordingly
        button.getStyleClass().addAll("taken", pieceType.toString());

        // Update the game
        updateGame();
        switchTurn();

    }


    /**
     * Disables a mini board.
     *
     * @param disable True if buttons are to be disabled. Otherwise, false.
     */
    private void disableAllButtons(boolean disable) {
        if (disable) {
            // Disable all buttons in the grid that aren't already disabled
            for (Button button : buttons) {
                if (!button.getStyleClass().contains("taken")) {
//                    button.getStyleClass().add("disabled");
//                    button.setDisable(true);
                    if (swapping) {
                        button.getStyleClass().removeAll("invalid", "oppturn");
                        button.getStyleClass().add("swapping");
                    }
                    if (!isPlayersTurn()){
                        button.getStyleClass().removeAll("swapping", "invalid");
                        button.getStyleClass().add("oppturn");
                    } else {
                        button.getStyleClass().removeAll("swapping", "oppturn");
                        button.getStyleClass().add("invalid");
                    }

                }
            }
        } else {
            // Enable all buttons that aren't already taken
            for (Button button : buttons) {
                if (!button.getStyleClass().contains("taken")) {
//                    button.setDisable(false);
                    button.getStyleClass().removeAll("swapping");
                    button.getStyleClass().removeAll("oppturn");
                }
            }
        }
    }


    //TODO update javadocs with updates to code
    /**
     * Starts to swap the mini grids. Gets the random position to swap, and swaps the mini boards in TicTacToeBoard.
     * Then updates text in the swap button to specify a board.
     */
    private void triggerSwap() {
        // Get random position to swap with and assign to ID, Pos, and Grid variables
        swapId2 = game.getRandMiniPosition(swapId1);

        moveInfo.setBoard1(swapId1);
        moveInfo.setBoard2(swapId2);
        swapPos1 = miniIdToPos.get(swapId1);
        swapPos2 = miniIdToPos.get(swapId2);
        swapGrid1 = miniPosToGrid.get(swapPos1);
        swapGrid2 = miniPosToGrid.get(swapPos2);
        // Get the pane and add the highlight/styles
        swapGrid1.getStyleClass().add("grid-1");
        swapGrid2.getStyleClass().add("grid-2");

        // Update swap button's text to show pos2
        swapButton.setText("Swap with " + swapPos2.toString() + " mini board");

        // Disable all buttons for swap to occur
        swapping = true;
        disableAllButtons(true);
        // Enable swap button
        swapButton.setDisable(false);
        // Clear style class/highlights from all grids
//        for (StackPane mini : miniPosToGrid.values()) {
//            System.out.println(mini);
//            mini.getStyleClass().removeAll("grid-1", "grid-2");
//        }

    }


    /**
     * Swaps two GridPanes and swaps mini boards in GameLogic as well.
     *
     * precondition: Received two indices that are swapped in board to swap in the controller/application.
     *              Player has clicked on the swap button to confirm/acknowledge the swap.
     * postcondition: Swaps two grid panes to line up with the swap in the board.
     *
     */

    @FXML
    private void onSwapClicked() {

        // Show message
        showMessage("Swapped!", "green");

        // Actually swap
        swap();


        // Reset swap button's text
        swapButton.setText("Swap mini board won with ...");
        swapButton.setDisable(true);
        Client.sendMove(moveInfo);

        switchTurn();

    }

    /**
     * Swaps the two stack panes by updating the dictionaries, removing the stack panes and then re-adding them
     * in the correct positions.
     */
    protected void swap() {
        // Replace the stack panes in the id-to-pos dictionary (miniIdToPos)

        miniIdToPos.replace(swapId1, swapPos2);
        miniIdToPos.replace(swapId2, swapPos1);
        // Get the stack panes that are being swapped
        swapGrid1 = miniPosToGrid.get(swapPos1);
        swapGrid2 = miniPosToGrid.get(swapPos2);
        // Replace the stack panes in the pos-to-stackpane dictionary (miniPosToGrid)
        miniPosToGrid.replace(swapPos1, swapGrid2);
        miniPosToGrid.replace(swapPos2, swapGrid1);

        // Swap boards in the game
        game.getBoard().swapMinis(swapId1, swapId2);


        System.out.println(swapPos1);
        System.out.println(swapPos2);

        // Clear the main grid
        tttGrid.getChildren().clear();
        // Add stack panes again
        // Sort first - code adapted from:
        // https://stackoverflow.com/questions/922528/how-can-i-sort-map-values-by-key-in-java
        SortedSet<Position> keys = new TreeSet<>(miniPosToGrid.keySet());
        for (Position key : keys) {
            StackPane stack = miniPosToGrid.get(key);
            tttGrid.add(stack, key.getCol(), key.getRow());
        }


        // Animate the two grids fade in/out
        FadeTransition out1 = swapOutAnimate(swapGrid1);
        FadeTransition out2 = swapOutAnimate(swapGrid2);
        FadeTransition in1 = swapInAnimate(swapGrid1);
        FadeTransition in2 = swapInAnimate(swapGrid2);
        out1.play();
        out2.play();
        in1.play();
        in2.play();
        // Hold transition (pause) for 2 seconds
        SequentialTransition transition = new SequentialTransition(
                new PauseTransition(Duration.seconds(2))
        );
        transition.play();

        // Remove highlights
//        grid1.getStyleClass().remove("grid-1");
//        grid2.getStyleClass().remove("grid-2");
        swapGrid1.getStyleClass().remove("grid-1");
        swapGrid2.getStyleClass().remove("grid-2");

        // Make grid clickable again
        swapping = false;
//        disableAllButtons(false);
//        enableValidButtons();

    }


    @Override
    protected void switchTurn() {

        super.switchTurn();
        // clear message field
        if (isPlayersTurn()) {
            showMessage("Your turn!", "green");
            disableAllButtons(true);
            enableValidButtons();

        } else {
            showMessage("Opponent's turn!", "purple");
            disableAllButtons(true);
        }

    }
    /**
     * Enables valid buttons in valid mini boards while disabling other buttons.
     */
    private void enableValidButtons() {
        // Get each position
        for (Map.Entry<Position, Position> entry : miniIdToPos.entrySet()) {

            // Get the grid pane
            StackPane stack = getPane(entry.getKey(), tttGrid);
            GridPane grid = (GridPane) stack.getChildren().get(stack.getChildren().size() -1);

            // If this is not a button in a miniboard that can be played in, set style on button to indicate invalid
            if (!validMinis.contains(entry.getKey())) {
                for (Node node : grid.getChildren()) {
                    if (!node.getStyleClass().contains("taken") && !node.getStyleClass().contains("invalid")) {
                        node.getStyleClass().add("invalid");
                    }
                }
            } else {
//                System.out.println("enable " + entry.getKey());

                // If this is a button that can be clicked, remove "invalid" style and enable button
                for (Node node : grid.getChildren()) {
//                    System.out.println(node.getStyleClass());

                    if (!node.getStyleClass().contains("taken")) {
                        node.getStyleClass().removeAll("invalid", "oppturn");
                    }
                }
            }
        }
    }

    /**
     * Animates the swap out (fade out) completed by swap().
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param grid grid involved in swap (fading out)
     * @return transition
     */
    private FadeTransition swapOutAnimate(StackPane grid) {
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(400), grid);
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        return fadeTransition;
    }

    /**
     * Animates the swap in (fade in) completed by swap().
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param grid grid involved in swap (fading in)
     * @return transition
     */
    private FadeTransition swapInAnimate(StackPane grid) {
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(400), grid);
        fadeTransition.setFromValue(0);
        fadeTransition.setToValue(1);
        return fadeTransition;
    }


    /**
     * Gets the stack pane at the row and column specified within the mainGrid.
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param pos Position in the grid
     * @param mainGrid main big grid
     * @return Mini stack pane at the specified row and column
     */
    private StackPane getPane(Position pos, GridPane mainGrid) {
        // Get row, column
        final int row = pos.getRow();
        final int column = pos.getCol();
        // Get the correct stack pane based on row and column
        return (StackPane)  mainGrid.getChildren().stream()
                .filter(node -> GridPane.getRowIndex(node) == row)
                .filter(node -> GridPane.getColumnIndex(node) == column)
                .findFirst().get();
    }


    /**
     * Displays the help message when the help button is clicked.
     */
    @FXML
    private void onHelpClicked() {
        // Show the text in an Alert of type information
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("""
                On your turn, place an X or O on any white square.
                The location of your move decides where your opponent must play next.
                  ie. Placing a piece in the center of any 3x3 grid will force your
                      opponent to play their next move in the center.
                If that 3x3 grid is full, your opponent can choose anywhere to play next.
                When anyone gets a 3-in-a-row in a 3x3 grid, they must press the button under the game to switch its position with another one at random.
                Get a 3-in-a-row of grids to win the game!
                """);
        alert.setHeaderText("9x9 Tic-Tac-Toe");
        alert.setTitle("How to play");
        alert.show();
    }

    /**
     * Shows the user that the move they made was an invalid move.
     *
     * Code adapted from:
     * https://stackoverflow.com/questions/39149242/how-can-i-do-an-error-messages-in-javafx
     */
    @FXML
    private void showMessage(String message, String color) {
        errorLabel.setText(message);
        errorLabel.setId("message-" + color);
    }
}