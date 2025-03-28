package project.app.games.tictactoe;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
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
    private GridPane grid;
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
                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        Button button = new Button();
                        button.setPrefWidth(40);
                        button.setPrefHeight(40);
                        miniGrid.add(button, l, k);
                        button.setOnMouseClicked(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {

                                // do sth handleClick(button, parent, k, l));
                                boolean validMove = miniBoard.placePiece(Position.indToPos(1), myPiece); // SOME MATH
                                if (validMove) {
                                    button.setText(myPiece.name());
                                    button.getStyleClass().add(".taken");
                                    button.getStyleClass().add(".x");
                                    button.setDisable(true);


                                    // Make moveInfo

                                    // Check if mini board won
                                    game.updateBoard();

                                }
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
     */
    protected void swap(){

    }

    /**
     * This method shows the user that the move they made was an invalid move.
     */
    protected void showInvalidMove() {
        //TODO CODE IMPLEMENTATION

    }

    protected void showInvalidMove(String errorMessage) {
        Label error = new Label(errorMessage);
    }
}
