package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
//import project.app.ListeningWindowController;
import project.app.games.GameSelectMenuController;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Observer;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class ChallengePlayerController extends ListeningWindowController implements Observer {
	@FXML private ListView<User> playersListView;
	private Timer updateTimer = new Timer();
	private Timer timeoutTimer = new Timer();

	public ChallengePlayerController(Stage stage, String gameType) {
		super(stage, "");

		updateTimer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				// TODO: if there are no players online, return to the game select menu
				// preferably open a dialog box telling the user this before sending them back
				updatePlayerView();
			}
		}, 5000, 5000);
	}

	@Override
	protected void initialize() throws IOException {
		updatePlayerView();
	}

	private void updatePlayerView() {
		playersListView.getItems().clear();
//		playersListView.getItems().addAll(Client.readAllUsersFromDB());
	}

	@FXML
	private void onChallengePayer() {
		User selectedPlayer = playersListView.getSelectionModel().getSelectedItem();

		if (selectedPlayer == null) {
			return;
		}

//		Client.challengePlayer(Client.getPlayer(), selectedPlayer, gameType);
		waitingForResponse();
	}

	@Override
	public void update(Object object) {
		super.update(object);

		if (! (object instanceof Match match)) {
			return;
		}
//		if (!match.getPlayers().contains(Client.getPlayer())) {
//			return;
//		}
		// TODO: we should probably make sure that the match is the same type as the one they requested but that should be implied like tf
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
//		Client.removeObserver(this);
//		controller.start();
	}

	public void waitingForResponse() {
		//TODO: switch the screen to be some loading gif and disable/invisible everything else
		timeoutTimer.schedule(new TimerTask() {
			@Override
			public void run() {
				// TODO: Dialog saying that the challenge request has timed out
				// on dialog close, return the player to the game select screen
//				Client.removeObserver(this);
				GameSelectMenuController gameSelectMenuController = new GameSelectMenuController(getStage());
				gameSelectMenuController.start();
			}
		}, 15000); // 15 seconds ?
	}
}
/*
	/**
	 * Initializes the challenge player view
	 * Called when the challenge player scene is first loaded
	 */
	public void initialize() {
		// TODO: Set up initial challenge player view
		// - Load FXML
		// - Set up UI components
		// - Configure initial state
	}*/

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
*/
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
    */
/*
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
    /*
}
