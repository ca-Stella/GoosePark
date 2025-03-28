package project.app.games.tictactoe;

import javafx.animation.FadeTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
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

public class TicTacToeController  implements Observer { //mextends AbstractGameController
    public GridPane tttGrid;
    private TicTacToeGameLogic game;
    private PieceType myPiece;

    public TicTacToeController() {
        //TODO EDIT LATER
        myPiece = PieceType.X;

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
                FadeTransition ft = new FadeTransition(Duration.millis(3000), miniGrid);
                // TEMPORARY
                if (i == 0 && j == 1) {
                    miniGrid.getStyleClass().add("grid-1");
                } else if (i == 2 && j == 0) {
                    miniGrid.getStyleClass().add("grid-2");
                }
                // TEMPORARY END
                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        Button button = new Button();
                        button.setPrefWidth(40);
                        button.setPrefHeight(40);
                        button.getStyleClass().add("grid-buttons");
                        miniGrid.add(button, l, k);
                        int finalI = i;
                        int finalJ = j;
                        button.setOnMouseClicked(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {
                                swap(Position.TOP, Position.BOTLEFT);
                                button.setText("X");
                                // Make moveInfo

                                // Check if mini board won
                            }
                        });
                    }
                }
                tttGrid.add(miniGrid, j, i);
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

    /**
     * Swaps two GridPanes.
     *
     * precondition: Received two indices that are swapped in board to swap in the controller/application
     * postcondition: Swaps two grid panes to line up with the board.
     *
     * @param pos1 Position of one of the grid pane.
     * @param pos2 Position of the second grid pane.
     */
    protected void swap(Position pos1, Position pos2) {
        // Define row, columns from positions
        int row1 = pos1.getRow();
        int col1 = pos1.getCol();
        int row2 = pos2.getRow();
        int col2 = pos2.getCol();

        // Get the grid panes
        GridPane grid1 = getPane(row1, col1, tttGrid);
        GridPane grid2 = getPane(row2, col2, tttGrid);
//        GridPane grid2 = (GridPane) tttGrid.getChildren().get(ind2);

        tttGrid.getChildren().removeAll(grid1, grid2);

//        grid1.getStyleClass().remove("grid-1");
//        grid1.getStyleClass().remove("grid-2");
//        grid2.getStyleClass().remove("grid-1");
//        grid2.getStyleClass().remove("grid-2");
//        grid1.getStyleClass().add("grid-1");
//        grid2.getStyleClass().add("grid-2");
        tttGrid.add(grid1, col2, row2);
        tttGrid.add(grid2, col1, row1);

        // Animate the two grids
        swapOutAnimate(grid1);
        swapOutAnimate(grid2);
        swapInAnimate(grid1);
        swapInAnimate(grid2);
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
     */
    private void swapOutAnimate(GridPane grid) {
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(400), grid);
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.play();
    }

    /**
     * Animates the swap in (fade in) completed by swap().
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param grid grid involved in swap (fading in)
     */
    private void swapInAnimate(GridPane grid) {
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(400), grid);
        fadeTransition.setFromValue(0);
        fadeTransition.setToValue(1);
        fadeTransition.play();
    }


    /**
     * Gets the grid pane at the row and column specified within the mainGrid.
     * This code has been adapted from:
     * https://stackoverflow.com/questions/69098062/how-to-swap-two-gridpane-nodes-in-javafx
     *
     * @param row integer of row of the mini grid
     * @param column integer of column of the mini grid
     * @param mainGrid main big grid
     * @return Mini grid pane at the specified row and column
     */
    private GridPane getPane(final int row, final int column, GridPane mainGrid) {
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
