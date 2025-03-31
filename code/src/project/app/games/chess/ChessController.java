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
	 * @param player       the client user
	 * @param opponent     the opponent user
	 * @param server       the server?
	 */
	public ChessController(Stage stage, User player, User opponent) {
		super(stage, null, player, opponent,"chess-view.fxml");
	}

	@Override
	protected void initialize() {
		ChessBoard chessBoard = new ChessBoard(grid);
		chessBoard.initializeBoard();
	}

}