package project.app.games.tictactoe;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.effect.InnerShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;
import javafx.stage.Popup;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.tictactoe.PieceType;
import project.data.games.tictactoe.Position;
import project.data.games.tictactoe.TicTacToeMiniBoard;
import project.net.Observer;
import project.net.Server;
import javafx.scene.control.Button;
import project.data.games.tictactoe.TicTacToeGameLogic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TicTacToeController  implements Observer { //mextends AbstractGameController
    public GridPane tttGrid;
    private Position swapPos1;
    private Position swapPos2;
    private GridPane swapGrid1;
    private Position swapId1;
    private Position swapId2;
    private GridPane swapGrid2;
    public Button swapButton;
    private TicTacToeGameLogic game;
    private PieceType myPiece;

    private HashMap<Position, Position> miniIdToPos;
    private HashMap<Position, GridPane> miniPosToGrid;
    private boolean buttonsDisabled; // If buttons should all be disabled or not
    public TicTacToeController() {
        //TODO EDIT LATER
        myPiece = PieceType.X;
        game = new TicTacToeGameLogic();
        miniIdToPos = new HashMap<>();
        miniPosToGrid = new HashMap<>();



    }

//	public TicTacToeController(User player, User opponent, Server server) {
//		super(player, opponent, server, "");
//        // Decide X and O players.
//	}

    @FXML
    public void initialize() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                TicTacToeMiniBoard miniBoard = new TicTacToeMiniBoard();
                GridPane miniGrid = new GridPane();
                miniGrid.getStyleClass().add("mini-grid");
                miniGrid.setMinWidth(128);
                miniGrid.setMaxWidth(128);
                miniGrid.setPadding(new Insets(2, 2, 2, 2));
                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        Button button = new Button();
                        button.setPrefWidth(40);
                        button.setPrefHeight(40);
                        button.getStyleClass().add("grid-buttons");
                        miniGrid.add(button, l, k);
                        int index = i * 3 + j;
                        final int finI = i;
                        final int finJ = j;
                        button.setOnMouseClicked(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {
                                if (buttonsDisabled) {
                                    System.out.println("nop");
                                } else {
                                    button.setText("X");
                                    // Make moveInfo

                                    // Check if mini board won

                                    // If won,
//                                    buttonsDisabled = true;


                                    swapWonGrid(Position.indToPos(index));
                                }

                            }
                        });

                    }
                }
                miniIdToPos.put(Position.indToPos(i*3 + j), Position.indToPos(i*3 + j));
                tttGrid.add(miniGrid, j, i);
                miniPosToGrid.put(Position.indToPos(i * 3 + j), miniGrid);
            }
        }
    }

    /**
     *
     */
    private void handleClick(Button self, TicTacToeMiniBoard parent, int row, int col) {

    }

    /**
     * Takes input from the network in the form of a string and creates a MoveInfo object.
     * @param object The input from the network.
     */
    @Override
    public void update(Object object) {

    }

    /**
     * Sends a message through the network.
     * @param string the message to send
     */
    protected void sendToNet(String string) {

    }

    //TODO update javadocs with updates to code
    /**
     * Starts to swap the grids. Gets the random position to swap, and swaps the mini boards in TicTacToeBoard.
     * Then updates text in the swap button to specify a board.
     *
     * @param pos Position of the board that the player has won
     */
    protected void swapWonGrid(Position pos) {
        // Get random position to swap with and assign to ID, Pos, and Grid variables
        swapId1 = pos;
        swapPos1 = miniIdToPos.get(swapId1);
        swapId2 = game.getRandMiniPosition(swapId1);
        swapPos2 = miniIdToPos.get(swapId2);
        swapGrid1 = getPane(swapPos1, tttGrid);
        swapGrid2 = getPane(swapPos2, tttGrid);

        // Update swap button's text to show pos2
        swapButton.setText("Swap with " + swapPos1.toString() + " mini board");

        // Enable swap button
        swapButton.setDisable(false);

        // Clear style class/highlights from all grids
        for (GridPane mini : miniPosToGrid.values()) {
            mini.getStyleClass().removeAll("grid-1", "grid-2");
        }

        // Get the pane and add the highlight/styles
        swapGrid1.getStyleClass().add("grid-1");
        swapGrid2.getStyleClass().add("grid-2");
    }


    /**
     * Swaps two GridPanes.
     *
     * precondition: Received two indices that are swapped in board to swap in the controller/application.
     *              Player has clicked on the swap with... button to confirm/acknowledge the swap.
     * postcondition: Swaps two grid panes to line up with the swap in the board.
     *
     */

    @FXML
    protected void onSwapClicked() {
        // Swap boards in the game
        //TODO
//        game.getBoard().swapMinis(pos1, pos2);

        GridPane grid1 = getPane(swapPos1, tttGrid);
        GridPane grid2 = getPane(swapPos2, tttGrid);

        swap(grid1, grid2);

        // Animate the two grids fade in/out
        FadeTransition out1 = swapOutAnimate(grid1);
        FadeTransition out2 = swapOutAnimate(grid2);
        FadeTransition in1 = swapInAnimate(grid1);
        FadeTransition in2 = swapInAnimate(grid2);
        out1.play();
        out2.play();
        in1.play();
        in2.play();

        SequentialTransition transition = new SequentialTransition(
                new PauseTransition(Duration.seconds(2))
        );
        transition.play();

        // Remove highlights
        grid1.getStyleClass().remove("grid-1");
        grid2.getStyleClass().remove("grid-2");

        // Make grid clickable again
        buttonsDisabled = false;

        // Reset swap button's text
        swapButton.setText("Swap board with board #");
//        swapButton.setDisable(true);
    }


    public void swap(GridPane grid1, GridPane grid2) {
//        Integer temp = GridPane.getRowIndex(n1);
//        GridPane.setRowIndex(n1, GridPane.getRowIndex(n2));
//        GridPane.setRowIndex(n2, temp);
//
//        temp = GridPane.getColumnIndex(n1);
//        GridPane.setColumnIndex(n1, GridPane.getColumnIndex(n2));
//        GridPane.setColumnIndex(n2, temp);
        miniPosToGrid.replace(swapPos1, swapGrid2);
        miniPosToGrid.replace(swapPos2, swapGrid1);
        tttGrid.getChildren().clear();
        for (Map.Entry<Position, GridPane> ent : miniPosToGrid.entrySet()) {
            tttGrid.add(ent.getValue(), ent.getKey().getCol(), ent.getKey().getRow());
        }
//        tttGrid.getChildren().remove(swapGrid1);
//        tttGrid.getChildren().remove(swapGrid2);
//        GridPane.setConstraints(swapGrid1, swapPos2.getCol(), swapPos2.getRow());
//        tttGrid.add(swapGrid1, swapPos2.getCol(), swapPos2.getRow());
//        GridPane.setConstraints(swapGrid2, swapPos1.getCol(), swapPos1.getRow());
//        tttGrid.add(swapGrid2, swapPos1.getCol(), swapPos1.getRow());


        miniIdToPos.replace(swapId1, swapPos2);
        miniIdToPos.replace(swapId2, swapPos1);

        System.out.println(miniIdToPos);
    }



    /**
     * This method shows the user that the move they made was an invalid move.
     */
    protected void showInvalidMove(String errorMessage) {
        Label error = new Label(errorMessage);
    }


    /**
     * Animates the swap out (fade out) completed by swap().
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param grid grid involved in swap (fading out)
     * @return transition
     */
    private FadeTransition swapOutAnimate(GridPane grid) {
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
    private FadeTransition swapInAnimate(GridPane grid) {
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(400), grid);
        fadeTransition.setFromValue(0);
        fadeTransition.setToValue(1);
        return fadeTransition;
    }



    /**
     * Gets the grid pane at the row and column specified within the mainGrid.
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param pos Position in the grid
     * @param mainGrid main big grid
     * @return Mini grid pane at the specified row and column
     */
    private GridPane getPane(Position pos, GridPane mainGrid) {
        final int row = pos.getRow();
        final int column = pos.getCol();
        return (GridPane) mainGrid.getChildren().stream()
                .filter(node -> GridPane.getRowIndex(node) == row)
                .filter(node -> GridPane.getColumnIndex(node) == column)
                .findFirst().get();
    }


    @FXML
    public void onHelpClicked() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("""
                Some text to describe tic-tac-toe mhm
                TEXT
                Some text to describe tic-tac-toe mhm
                
                For more information, please visit [link-to-README.md] or something
                """);
        alert.setHeaderText("\n9x9 Tic-Tac-Toe");
        alert.setTitle("Information");
        alert.show();
    }

}
