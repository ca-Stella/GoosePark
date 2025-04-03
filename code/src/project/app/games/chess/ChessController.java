package project.app.games.chess;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.chess.ChessBoard;
import project.data.games.chess.PieceType;
import project.net.Server;

import java.util.Arrays;
import java.util.Optional;

public class ChessController extends AbstractGameController {
	@FXML private Pane gamePane;
	private ChessBoard board;

	/**
	 * Create a chess controller.
	 * @param stage The stage the application is running on.
	 * @param gameID The gameID of this game.
	 * @param initialPlayer The player who is starting this game.
	 * @param opponent The opponent of the player on the client.
	 */
	public ChessController(Stage stage, String gameID, User initialPlayer, User opponent) {
		super(stage, "chess-view.fxml", gameID, initialPlayer, opponent);
	}

//	@Override
//	protected void initialize() {
//		ChessBoard chessBoard = new ChessBoard(grid);
//		chessBoard.initializeBoard();
//	}
	@FXML
	protected void initialize() {
		System.out.println("ChessController initialize() called.");

		// Create a new GridPane for the chess board.
		GridPane chessGrid = new GridPane();
		// Optionally, set preferred size, style, etc.
		chessGrid.setPrefSize(400, 400);

		// Add the chess grid to the gamePane (which is your background Pane)
		gamePane.getChildren().add(chessGrid);
		chessGrid.toFront();
		chessGrid.setMouseTransparent(false);
		gamePane.setMouseTransparent(false);
//		gamePane.widthProperty().addListener((obs, oldVal, newVal) -> {
//			double paneWidth = newVal.doubleValue();
//			double gridWidth = chessGrid.getPrefWidth();
//			chessGrid.setLayoutX((paneWidth - gridWidth) / 2);
//		});
//
//		gamePane.heightProperty().addListener((obs, oldVal, newVal) -> {
//			double paneHeight = newVal.doubleValue();
//			double gridHeight = chessGrid.getPrefHeight();
//			chessGrid.setLayoutY((paneHeight - gridHeight) / 2);
//		});


		// Now pass the chessGrid to your ChessBoard so it can add tiles to it.
		ChessBoard board = new ChessBoard(chessGrid);
		board.initializePieces();
	}

}