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
	@FXML
	private Button backButton;

	private final MatchManager.GameType gameType;
	private Timeline queueTimer;
	private int queueTimeSeconds = 0;
	private int estimatedWaitTime = 0;

	public InQueueController(Stage stage, GameType gameType) {
		super(stage, "queue-wait-screen.fxml");
		this.gameType = gameType;
	}

	/**
	 * Connects and initializes UI components after FXML loading
	 * Overrides parent connect method instead of using initialize
	 */
	@Override
	protected void connect() throws IOException {
		// Initialize queue timer
		queueTimer = new Timeline(
				new KeyFrame(Duration.seconds(1), e -> {
					queueTimeSeconds++;
					updateQueueTime(queueTimeSeconds);
				})
		);
		queueTimer.setCycleCount(Animation.INDEFINITE);
		Client.joinQueue(Client.getUser(), gameType);
	}

	/**
	 * Updates the displayed queue time
	 *
	 * @param seconds Time spent in queue in seconds
	 */
	public void updateQueueTime(int seconds) {
		int minutes = seconds / 60;
		int remainingSeconds = seconds % 60;

		// Update progress bar if we have an estimated wait time
		if (estimatedWaitTime > 0) {
			double progress = Math.min(1.0, (double) seconds / estimatedWaitTime);
		}
	}

	/**
	 * Leaves the current matchmaking queue
	 *
	 * @return True if successfully left queue, false otherwise
	 */
	@FXML
	private void onBack() {
		// Stop queue timer
		queueTimer.stop();

		// Update UI
		Client.leaveQueue(Client.getUser(), gameType);
		switchWindow(new GameSelectMenuController(getStage()));
	}

	@Override
	public void update(Message message) {
		if (message.type == MessageType.MATCH_CREATED) {
			Match match = (Match) message.data;

			if (!match.getPlayers().contains(Client.getUser())) {
				return;
			}
			queueTimer.stop();
			Client.leaveQueue(Client.getUser(), gameType);

			AbstractController controller;

			switch (GameType.fromGameID(match.getGameID())) {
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
	 * @param userElo  User's Elo rating for the selected game
	 * @return Estimated wait time in seconds
	 */
	public int showEstimatedWaitTime(MatchManager.GameType gameType, int userElo) {
		// Mock calculation for estimated wait time
		// TODO: Replace with actual estimate from MatchManager
		int estimatedWait = 60 + (Math.abs(userElo - 1500) / 10);

		// code here...
		return estimatedWait;
	}
}
