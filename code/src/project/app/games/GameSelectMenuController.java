package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.authentication.LogInController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.app.authentication.LogInController;
import project.app.matchmaking.ChallengePlayerController;
import project.app.matchmaking.InQueueController;
import project.data.authentication.User;
import project.data.matchmaking.Match;

import java.util.ArrayList;

/**
 * GameSelectMenuController
 *
 * This class is the controller for the GUI that appears after a player selects "play game" and allows the player to
 * choose one of the available games and to either join queue or challenge another player for the selected game.
 *
 * Very important to call changeWindow() whenever another controller is started so that this observer is removed from
 * client's list of observers
 *
 * @author Fred Dilger
 */
public class GameSelectMenuController extends ListeningWindowController {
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
		//TODO insert logout-button

		// Load login controller{
		switchWindow(new LogInController(getStage()));
	}

	/**
	 * Sends the player to the challenge player window to select a player to challenge
	 */
	@FXML
	protected void onChallengePlayer() {
		switchWindow(new ChallengePlayerController(getStage(), selectedGame));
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
		switchWindow(new InQueueController(getStage(), selectedGame));
	}

	@FXML
	protected void onSelectTicTacToe() {
//		selectedGame = "tictactoe";
		System.out.println("TicTacToe");
		// TODO I wrote this just for now to test
		switchWindow(new TicTacToeController(getStage(), null));
	}

	@FXML
	protected void onSelectConnect4() {
//		selectedGame = "connect4";

		System.out.println("C4");
		switchWindow(new Connect4Controller(getStage(), null));
	}

	@FXML
	protected void onSelectChess() {
//		selectedGame = "chess";
		System.out.println("Chess");
	}

	@FXML
	protected void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}
}
