package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.profile.ProfileButton;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Client;

import java.io.IOException;

/**
 * GameOverController
 *
 * This class is the controller GUI that appears after a game has concluded, allows the player to see the result of the
 * game as well as view the other players profile and potentially add them as a friend
 *
 * @author Fred Dilger
 */
public class GameOverController extends ListeningWindowController {
	@FXML private Button continueButton;
	@FXML private Button playerProfileButton;
	@FXML private Button opponentProfileButton;
	@FXML private Button addFriendButton;
	private final GameData gameData;

	/**
	 * Displays the game result to the player as well as the elo that was gained or lost from the match.
	 * @param gameData the data from the game that was just completed
	 */
	public GameOverController(Stage stage, GameData gameData) {
		super(stage,"game-over.fxml");
		this.gameData = gameData;
	}

	/**
	 * Disable the add friend button if the friend has already been added.
	 */
	@Override
	protected void initialize() throws IOException {
		super.initialize();

		// TODO: disable add friend button ?
//		playerProfileButton = (Button) new ProfileButton(Client.getUser());
//		opponentProfileButton = (Button) new ProfileButton(gameData.getOpponent());
	}

	/**
	 * Return the player to the game select menu
	 */
	@FXML
	private void onPlayAgain() {
		switchWindow(new GameSelectMenuController(getStage()));
	}

	/**
	 * Return the player to the main menu
	 */
	@FXML
	private void onMainMenu() {
		switchWindow(new MainMenuController(getStage()));
	}

	/**
	 * Send a friend request to your opponent through the server
	 */
	@FXML
	private void onAddFriend() {
		Client.sendFriendRequest(new Client.FriendRequest(Client.getUser().getUserID(), gameData.getOpponentID()));
	}
}
