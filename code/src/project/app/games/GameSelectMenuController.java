package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import project.app.AbstractController;
import project.data.profile.User;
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

	public GameSelectMenuController(Server server, User player) {
		super(FXML_PATH);
		this.server = server;
		this.player = player;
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
