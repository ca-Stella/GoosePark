package project.app.matchmaking;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Callback;
import project.app.AbstractController;
import project.app.ListeningWindowController;
import project.app.games.GameSelectMenuController;
import project.app.games.chess.ChessController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Observer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class ChallengePlayerController extends ListeningWindowController implements Observer {
	@FXML private AnchorPane waitingPane;
	@FXML private AnchorPane challengePane;
	@FXML private ListView<User> playersListView;
	private Timer updateTimer = new Timer();
	private Timer timeoutTimer = new Timer();
	private MatchManager.GameType gameType;

	public ChallengePlayerController(Stage stage, MatchManager.GameType gameType) {
		super(stage, "challenge-wait-screen.fxml");
		this.gameType = gameType;

		updateTimer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				// TODO: if there are no players online, return to the game select menu
				// preferably open a dialog box telling the user this before sending them back
				Platform.runLater(() -> updatePlayerView());
			}
		}, 5000, 5000);
	}

	@Override
	protected void initialize() throws IOException {
		playersListView.setCellFactory(new Callback<>() {
			@Override
			public ListCell<User> call(ListView<User> listView) {
				return new ListCell<>() {
					@Override
					protected void updateItem(User user, boolean empty) {
						super.updateItem(user, empty);
						if (empty || user == null) {
							setText(null);
						} else {
							setText(user.getUsername());
						}
					}
				};
			}
		});
		updatePlayerView();
	}

	private void updatePlayerView() {
		playersListView.getItems().clear();
		ArrayList<User> onlinePlayers = Client.getOnlineUsers();
		onlinePlayers.remove(Client.getUser());
		playersListView.getItems().addAll(Client.getOnlineUsers());
	}

	@FXML
	private void onChallengePlayer() {
		updateTimer.cancel();
		User selectedPlayer = playersListView.getSelectionModel().getSelectedItem();

		if (selectedPlayer == null) {
			return;
		}

		Client.challengePlayer(new Client.ChallengeRequest(
			Client.getUser().getUserID(),
			selectedPlayer.getUserID(),
			gameType));
		waitingForResponse();
	}

	@Override
	public void update(Message message) {
		super.update(message);
		if (message.type == MessageType.MATCH_CREATED) {
			Match match = (Match) message.data;

			if (!match.getPlayers().contains(Client.getUser())) {
				return;
			}
		// TODO: we should probably make sure that the match is the same type as the one they requested but that should be implied like tf
			AbstractController controller;
			switch (gameType) {
				case TIC_TAC_TOE -> controller = new TicTacToeController(getStage(), match);
				case CONNECT4 -> controller = new Connect4Controller(getStage(), match);
				case CHESS -> controller = new ChessController(getStage(), match);
				default -> {
					return;
				}
			}
			switchWindow(controller);
		}
	}

	public void waitingForResponse() {
		challengePane.setVisible(false);
		waitingPane.setVisible(true);
		//TODO: switch the screen to be some loading gif and disable/invisible everything else
		timeoutTimer.schedule(new TimerTask() {
			@Override
			public void run() {
				// TODO: Dialog saying that the challenge request has timed out
				// on dialog close, return the player to the game select screen
				Platform.runLater(() -> switchWindow(new GameSelectMenuController(getStage())));
			}
		}, 15000); // 15 seconds ?
	}

	@Override
	public void switchWindow(AbstractController controller) {
		timeoutTimer.cancel();
		super.switchWindow(controller);
	}

//	/**
//	 * Loads the player's friends list to display as potential opponents
//	 *
//	 * @param user Current user whose friends list should be loaded
//	 */
//	public void loadFriendsList(User user) {
//		// TODO:
//		// - Retrieve friends list from user profile
//		// - Populate UI with friend entries
//		// - Show online status if available
//	}
//	/**
//	 * Searches for a player by username to challenge
//	 *
//	 * @param username Username to search for
//	 * @return True if player found, false otherwise
//	 */
//	public boolean searchPlayer(String username) {
//		// TODO:
//		// - Query database for user with matching username
//		// - Display result if found
//		// - Show appropriate message if not found
//		return false;
//	}
//	/**
//	 * Filters the player list based on selected game type
//	 *
//	 * @param gameType Type of game to filter by (chess, tictactoe, connect4)
//	 */
//	public void filterByGameType(String gameType) {
//		// TODO:
//		// - Update displayed player list to show only players who play selected game
//		// - Highlight players with similar Elo ratings
//	}
}
