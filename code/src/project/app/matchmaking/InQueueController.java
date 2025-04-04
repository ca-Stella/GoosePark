package project.app.matchmaking;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;
import project.app.AbstractController;
import project.app.ListeningWindowController;
import project.app.games.GameSelectMenuController;
import project.app.games.chess.ChessController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.data.matchmaking.MatchManager.GameType;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;

import java.io.IOException;

public class InQueueController extends ListeningWindowController {
	@FXML private Button cancelButton;
	@FXML private ImageView connectButton;

	@FXML private Label queueTimeLabel;
	@FXML private Label estimatedWaitLabel;
	@FXML private Label queueStatusLabel;
	@FXML private Button cancelQueueButton;
	@FXML private ProgressBar queueProgressBar;

	private final MatchManager.GameType gameType;
	private User currentUser;
	private MatchManager.GameType currentGameType;
	private Timeline queueTimer;
	private int queueTimeSeconds = 0;
	private int estimatedWaitTime = 0;

	public InQueueController(Stage stage, GameType gameType) {
		super(stage, "in-queue-view.fxml");
		this.gameType = gameType;
	}

	/**
	 * Connects and initializes UI components after FXML loading
	 * Overrides parent connect method instead of using initialize
	 */
	@Override
	protected void initialize() throws IOException {
		// Initialize queue timer
		queueTimer = new Timeline(
				new KeyFrame(Duration.seconds(1), e -> {
					queueTimeSeconds++;
					updateQueueTime(queueTimeSeconds);
				})
		);
		queueTimer.setCycleCount(Animation.INDEFINITE);

		// Set up cancel button action
		cancelQueueButton.setOnAction(e -> onCancel());
	}

	/**
	 * Updates the displayed queue time
	 *
	 * @param seconds Time spent in queue in seconds
	 */
	public void updateQueueTime(int seconds) {
		int minutes = seconds / 60;
		int remainingSeconds = seconds % 60;
		queueTimeLabel.setText(String.format("Queue Time: %02d:%02d", minutes, remainingSeconds));

		// Update progress bar if we have an estimated wait time
		if (estimatedWaitTime > 0) {
			double progress = Math.min(1.0, (double)seconds / estimatedWaitTime);
			queueProgressBar.setProgress(progress);
		}
	}

	/**
	 * Joins the matchmaking queue for the selected game type
	 *
	 * @param user Current user joining the queue
	 * @param gameType Type of game to queue for
	 * @return True if successfully joined queue, false otherwise
	 */
	public boolean joinQueue(User user, MatchManager.GameType gameType) {
		// ---- PENDING REVIEW ----
		this.currentUser = user;
		this.currentGameType = gameType;

		// Update UI to show active queue status
		queueStatusLabel.setText("Searching for " + gameType.toString() + " match...");

		// Reset and start queue timer
		queueTimeSeconds = 0;
		updateQueueTime(0);
		queueTimer.play();

		// Calculate and show estimated wait time
		// estimatedWaitTime = showEstimatedWaitTime(gameType, user.getElo(gameType));

		// Show queue statistics periodically
		// showQueueStats(gameType);

		// TODO: Add actual queue logic with MatchManager
		return true;
	}

	/**
	 * Leaves the current matchmaking queue
	 *
	 * @return True if successfully left queue, false otherwise
	 */
	@FXML
	private void onCancel() {
		// Stop queue timer
		queueTimer.stop();

		// Update UI
		queueStatusLabel.setText("Queue cancelled");
		Client.leaveQueue(Client.getUser(), currentGameType);
		switchWindow(new GameSelectMenuController(getStage()));
	}

	@Override
	public void update(Message message) {
		if (message.type == MessageType.MATCH_CREATED) {
			Match match = (Match) message.data;

			if (!match.getPlayers().contains(Client.getUser())) {
				return;
			}
			// TODO: maybe we should make the getGameType return a GamType?????????????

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

	/**
	 * Shows estimated wait time based on current queue conditions
	 *
	 * @param gameType Type of game queue
	 * @param userElo User's Elo rating for the selected game
	 * @return Estimated wait time in seconds
	 */
	public int showEstimatedWaitTime(MatchManager.GameType gameType, int userElo) {
		// Mock calculation for estimated wait time
		// TODO: Replace with actual estimate from MatchManager
		int estimatedWait = 60 + (Math.abs(userElo - 1500) / 10);

		// code here...
        return estimatedWait;
    }

	/**
	 * Displays current queue statistics
	 *
	 * @param gameType Type of game queue to show stats for
	 */
	@FXML
	public void showQueueStats(MatchManager.GameType gameType) {
		// TODO: Implement actual queue statistics from MatchManager
		// Would populate additional UI elements with queue size, etc.
	}

	/**
	 * Handles match found event
	 *
	 * @param gameId ID of the created match
	 * @param opponent Matched opponent
	 */
	public void matchFound(String gameId, User opponent) {
		// Stop the queue timer
		queueTimer.stop();

		// Update UI to show match found
		queueStatusLabel.setText("Match Found!");

		// TODO: Display match found dialog with opponent info
		// TODO: Add buttons for accepting or declining match
	}
}
