package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.User;

import java.util.ArrayList;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Client;
import project.net.Observer;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class ChallengePlayerController extends AbstractController implements Observer {
	@FXML private ListView<User> playersListView;
	private Timer updateTimer;

	public ChallengePlayerController(Stage stage) {
		super(stage, "");
		updateTimer = new Timer();
		updateTimer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				updatePlayerView();
			}
		}, 5000, 5000);
	}

	@Override
	protected void connect() throws IOException {
		updatePlayerView();
	}

	private void updatePlayerView() {
		playersListView.getItems().clear();
		playersListView.getItems().addAll(Client.readAllUsersFromDB());
	}

	@FXML
	private void onChallengePayer() {
		User selectedPlayer = playersListView.getSelectionModel().getSelectedItem();

		if (selectedPlayer == null) {
			return;
		}

//		Client.challengePlayer(Client.getPlayer(), selectedPlayer);
//		waitingForResponse();
	}

	@Override
	public void update(Object object) {
		if (! (object instanceof Match match)) {
			return;
		}
//		if (!match.getPlayers().contains(Client.getPlayer())) {
//			return;
//		}
//		User opponent = match.getPlayer(0).equals(Client.getPlayer()) ?
//			match.getPlayer(1) : match.getPlayer(0);
//		AbstractController controller = null;
//		switch (gameType) {
//			case "tictactoe":
//				controller = new TicTacToeController(getStage(), match);
//			case "connect4":
//				controller = new Connect4Controller(getStage(), match);
//			case "chess":
//				controller = new ChessController(getStage(), match);
//		}
//		controller.start();
	}
}
	/**
	 * Initializes the challenge player view
	 * Called when the challenge player scene is first loaded
	 */
	public void initialize() {
		// TODO: Set up initial challenge player view
		// - Load FXML
		// - Set up UI components
		// - Configure initial state
	}

	/**
	 * Loads the player's friends list to display as potential opponents
	 *
	 * @param user Current user whose friends list should be loaded
	 */
	public void loadFriendsList(User user) {
		// TODO:
		// - Retrieve friends list from user profile
		// - Populate UI with friend entries
		// - Show online status if available
	}

	/**
	 * Searches for a player by username to challenge
	 *
	 * @param username Username to search for
	 * @return True if player found, false otherwise
	 */
	public boolean searchPlayer(String username) {
		// TODO:
		// - Query database for user with matching username
		// - Display result if found
		// - Show appropriate message if not found
		return false;
	}

	/**
	 * Sends a challenge request to the selected player
	 *
	 * @param challengedPlayer User to challenge
	 * @param gameType Type of game to play (chess, tictactoe, connect4)
	 * @return True if challenge sent successfully, false otherwise
	 */
	public boolean sendChallenge(User challengedPlayer, String gameType) {
		// TODO:
		// - Create and send challenge request to selected player
		// - Handle network communication
		// - Wait for response or timeout
		return false;
	}

	/**
	 * Cancels a pending challenge request
	 *
	 * @param challengeId ID of the challenge to cancel
	 */
	public void cancelChallenge(String challengeId) {
		// TODO:
		// - Find challenge by ID
		// - Send cancellation message
		// - Update UI to reflect cancellation
	}

	/**
	 * Filters the player list based on selected game type
	 *
	 * @param gameType Type of game to filter by (chess, tictactoe, connect4)
	 */
	public void filterByGameType(String gameType) {
		// TODO:
		// - Update displayed player list to show only players who play selected game
		// - Highlight players with similar Elo ratings
	}
}