package project.app.games.chess;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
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
	public ChessController(User player, User opponent, Server server) {
		super(player, opponent, server, "chess-view.fxml");
	}

	@FXML
	private void initialize() {
		board = new ChessBoard(grid);
		// set up the board
		board.initializeBoard();

	}

}