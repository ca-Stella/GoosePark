package project.app.games.chess;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.chess.ChessBoard;
import project.net.Server;

public class ChessController extends AbstractGameController {
	@FXML private GridPane grid;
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

	@Override
	protected void initialize() {
		ChessBoard chessBoard = new ChessBoard(grid);
		chessBoard.initializeBoard();
	}

}