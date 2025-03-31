package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.games.GameSelectMenuController;
import project.app.games.chess.ChessController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Observer;

public class InQueueController extends AbstractController implements Observer {
	@FXML private Button cancelButton;
	@FXML private ImageView connectButton;

	private final String gameType;

	public InQueueController(Stage stage, String gameType) {
		super(stage, "in-queue-view.fxml");
//		Client.addObserver(this);
		this.gameType = gameType;
	}

	@FXML
	private void onCancel() {
		// TODO: remove player from queue
//		Client.leaveQueue(Client.getUser(), gameType);
//		Client.removeObserver(this);
		GameSelectMenuController gameSelectMenuController = new GameSelectMenuController(getStage());
		gameSelectMenuController.start();
	}

	@Override
	public void update(Object object) {
		if (!(object instanceof Match match)) {
			return;
		}
		// TODO: change to use messages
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
