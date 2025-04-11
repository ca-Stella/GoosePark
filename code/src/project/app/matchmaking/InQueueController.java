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

	private final MatchManager.GameType gameType;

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
		Client.joinQueue(Client.getUser(), gameType);
	}

	/**
	 * Leaves the current matchmaking queue
	 *
	 * @return True if successfully left queue, false otherwise
	 */
	@FXML
	void onBack() {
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
}
