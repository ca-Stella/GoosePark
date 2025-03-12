package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import project.app.IController;
import project.data.profile.User;
import project.net.Server;

import java.io.IOException;

public class GameMenuController implements IController {
	private static final String FXML_PATH = "game-menu-view.fxml";
	@FXML protected Button logoutButton;
	@FXML protected Button challengePlayerButton;
	@FXML protected Button joinQueueButton;
	@FXML protected Button ticTacToeButton;
	@FXML protected Button chessButton;
	@FXML protected Button connect4Button;
	@FXML protected Label usernameLabel;

	private String selectedGame; // this should probably be an enum
	private final Server server;
	private final User player;

	public GameMenuController(Server server, User player) {
		this.server = server;
		this.player = player;
	}

	/**
	 * Loads the resource files from FXML_PATH,
	 * then sets the stage's scene to the game menu.
	 *
	 * @param stage The application stage that this window will be run on
	 * @throws IOException if a file path does not point to a valid file or if there were issues loading the scene
	 */
	public void start(Stage stage) throws IOException {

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
		selectedGame = "tictactoe";
	}

	@FXML
	protected void onSelectConnect4() {
		selectedGame = "connect4";
	}

	@FXML
	protected void onSelectChess() {
		selectedGame = "chess";
	}
}
