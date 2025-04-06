package project.app.games.chess;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.chess.ChessBoard;
import project.data.matchmaking.Match;
import project.net.Server;

public class ChessController extends AbstractGameController {
	@FXML private GridPane grid;
	private ChessBoard board;

	/**
	 * Create a chess controller.
	 * @param stage The stage the application is running on.
	 * @param match The match for this game
	 */
	public ChessController(Stage stage, Match match) {
		super(stage, "chess-view.fxml", match);
	}

	@Override
	protected void initialize() {
		ChessBoard chessBoard = new ChessBoard(grid);
		chessBoard.initializeBoard();
	}

}