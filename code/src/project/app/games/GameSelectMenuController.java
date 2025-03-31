package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.games.tictactoe.TicTacToe;
import project.app.games.tictactoe.TicTacToeController;
import project.app.games.tictactoe.TicTacToeGameWindowController;
import project.data.authentication.User;
import project.net.Server;

/**
 * GameSelectMenuController
 *
 * This class is the controller for the GUI that appears after a player selects "play game" and allows the player to
 * choose one of the available games and to either join queue or challenge another player for the selected game.
 *
 * @author Fred Dilger
 */
public class GameSelectMenuController extends AbstractController {
	@FXML private Button logoutButton;
	@FXML private Button challengePlayerButton;
	@FXML private Button joinQueueButton;
	@FXML private Button ticTacToeButton;
	@FXML private Button chessButton;
	@FXML private Button connect4Button;
	@FXML private Label usernameLabel;

	private String selectedGame; // TODO: use GameType enum

	public GameSelectMenuController(Stage stage) {
		super(stage, "game-select-menu.fxml");
	}

	/**
	 * Logs the player out of the application and returns them to the login page.
	 */
	@FXML
	protected void onLogout() {

	}

	/**
	 * Opens a players selection dialog and then sends a packet to the server containing the selected game
	 * and a message to challenge the selected player
	 */
	@FXML
	protected void onChallengePlayer() {

	}

	/**
	 * Create a dialog box that will show a list of online players.
	 * The user can select one to challenge.
	 * @return The selected player or null if no player is selected.
	 */
	private User selectUserDialog() {
		return null;
	}

	/**
	 * Send a packet to the server containing the selected game
	 * and a request to join the queue
	 */
	@FXML
	protected void onJoinQueue() {

	}

	@FXML
	protected void onSelectTicTacToe() {
//		selectedGame = "tictactoe";
		// TODO WILL DELETE; FOR NOW

		//TicTacToeGameWindowController ticTacToeController = new TicTacToeGameWindowController(getStage(), null, null);
		TicTacToeController ticTacToeController = new TicTacToeController(getStage(), null, null);
		ticTacToeController.start();
	}

	@FXML
	protected void onSelectConnect4() {
//		selectedGame = "connect4";
	}

	@FXML
	protected void onSelectChess() {
//		selectedGame = "chess";
	}
}
