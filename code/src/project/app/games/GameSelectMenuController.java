package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.authentication.LogInController;
import project.app.matchmaking.ChallengePlayerController;
import project.app.matchmaking.InQueueController;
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
		LogInController logInController = new LogInController(getStage());
		logInController.start();
	}

	/**
	 * Sends the player to the challenge player window to select a player to challenge
	 */
	@FXML
	protected void onChallengePlayer() {
		ChallengePlayerController challengePlayerController = new ChallengePlayerController(getStage());
		challengePlayerController.load();
	}

	/**
	 * Send a packet to the server containing the selected game
	 * and a request to join the queue
	 */
	@FXML
	protected void onJoinQueue() {
		if (selectedGame == null) {
			return;
		}
//		Client.joinQueue(Client.getUser(), selectedGame);
		InQueueController inQueueController = new InQueueController(getStage(), selectedGame);
		inQueueController.start();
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
