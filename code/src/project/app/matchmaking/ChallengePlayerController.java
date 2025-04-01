package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import project.app.AbstractController;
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
