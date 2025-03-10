package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public abstract class AbstractGameController {
	private static final String BASE_WINDOW_FXML_PATH = "base-window-view.fxml";

	@FXML public Pane gamePane;
	@FXML public Button playerProfileButton;
	@FXML public Button opponentProfileButton;
	@FXML public Button forfeitButton;
	@FXML public Button sendMessageButton;
	@FXML public TextField chatTextField;
	private final String gameFXMLPath;
	private final User player;
	private final User opponent;
	private final Server server;

	public AbstractGameController(String gameFXMLPath) {
		this.gameFXMLPath = gameFXMLPath;
	}

	public void start() {

	}

	private void endGame() {

	}

	@FXML
	protected void onForfeit() {

	}

	private void switchTurn() {

	}

	private void sendMessage(String message) {

	}

	private void updateChat() {

	}

	private void viewProfile(User player) {

	}

	@FXML
	protected void onViewPlayerProfile() {

	}

	@FXML
	protected void onViewOpponentProfile() {

	}

	public User getOpponent() {
		return opponent;
	}
}
