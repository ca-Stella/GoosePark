package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.app.authentication.LogInController;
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
	@FXML private ToggleGroup gameSelectGroup;
	@FXML private ToggleGroup playOptionGroup;

	private String selectedGame; // TODO: use GameType enum

	public GameSelectMenuController(Stage stage) {
		super(stage, "game-select-menu.fxml");


	}

	/**
	 * Logs the player out of the application and returns them to the login page.
	 */
	@FXML
	protected void onLogOut() {
		//TODO ANYTHING

		// Load login controller
		LogInController logInController = new LogInController(getStage());
		logInController.start();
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
		System.out.println("TicTacToe");
		playOptionGroup.getToggles().forEach(toggle -> {
			Node node = (Node) toggle ;
			node.setDisable(false);
		});
	}

	@FXML
	protected void onSelectConnect4() {
//		selectedGame = "connect4";
		System.out.println("C4");
		playOptionGroup.getToggles().forEach(toggle -> {
			Node node = (Node) toggle ;
			node.setDisable(false);
		});
	}

	@FXML
	protected void onSelectChess() {
//		selectedGame = "chess";
		System.out.println("Chess");
		playOptionGroup.getToggles().forEach(toggle -> {
			Node node = (Node) toggle ;
			node.setDisable(false);
		});
	}

	@FXML
	protected void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}
}
