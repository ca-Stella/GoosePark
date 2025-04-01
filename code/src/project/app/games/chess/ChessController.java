package project.app.games.chess;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.chess.ChessBoard;
import project.data.games.chess.PieceType;
import project.net.Server;

import java.util.Arrays;
import java.util.Optional;

public class ChessController extends AbstractGameController {
	@FXML
	GridPane grid;
	private ChessBoard board;

	/**
	 * @param player       the client user
	 * @param opponent     the opponent user
	 * @param stage       the server?
	 */
	public ChessController(Stage stage, User player, User opponent) {
		super(stage, null, opponent, player, "chess-view.fxml");
	}

	@FXML
	private void initialize() {
		board = new ChessBoard(grid);
		// set up the board
		board.initializePieces();
	}

}