package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import project.app.AbstractController;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Server;

/**
 * GameOverController
 *
 * This class is the controller GUI that appears after a game has concluded, allows the player to see the result of the
 * game as well as view the other players profile and potentially add them as a friend
 *
 * @author Fred Dilger
 */
public class GameOverController extends AbstractController {
	@FXML private Button continueButton;
	@FXML private Button payerProfileButton;
	@FXML private Button opponentProfileButton;
	@FXML private Button addFriendButton;
	private final GameData gameData;
	private final User player;
	private final User opponent;
	private final Server server;

	/**
	 * Displays the game result to the player as well as the elo that was gained or lost from the match.
	 * @param player the client user
	 * @param opponent the opponent user
	 * @param server the server?
	 * @param gameData the data from the game that was just completed
	 */
	public GameOverController(User player, User opponent, Server server, GameData gameData, GameData gameData1) {
		super("");
		this.player = player;
		this.opponent = opponent;
		this.server = server;
		this.gameData = gameData1;
	}

	/**
	 * Disable the add friend button if the friend has already been added.
	 */
	@FXML
	private void initialize() {}

	/**
	 * Return the player to the game select menu (maybe the main menu)
	 */
	@FXML
	private void onContinue() {

	}

	/**
	 * Open a new profile window for the chosen player.
	 *
	 * @param player The selected player, this can either be yourself or your opponent
	 */
	private void viewProfile(User player) {

	}

	@FXML
	private void onViewPayerProfile() { viewProfile(player); }

	@FXML
	private void onViewOpponentProfile() { viewProfile(opponent); }

	/**
	 * Send a friend request to your opponent through the server
	 */
	@FXML
	private void onAddFriend() {}
}
