package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import project.app.IController;
import project.data.profile.User;
import project.net.Server;

import java.io.IOException;

/**
 * AbstractGameController
 *
 * This class is the controller for the GUI that is surrounding the game, including the chat box, forfeit option
 * and viewing your and the opponents profile.
 *
 * @author Fred Dilger
 */
public abstract class AbstractGameController implements IController {
	private static final String BASE_WINDOW_FXML_PATH = "base-window-view.fxml";

	@FXML public Pane gamePane;
	@FXML public Button playerProfileButton;
	@FXML public Button opponentProfileButton;
	@FXML public Button forfeitButton;
	@FXML public Button sendMessageButton;
	@FXML public TextField chatTextField;
	@FXML public TextField messageTextField;
	private final String gameFXMLPath;
	private final User player;
	private final User opponent;
	private final Server server;

	public AbstractGameController(User player, User opponent, Server server, String gameFXMLPath) {
		this.player = player;
		this.opponent = opponent;
		this.server = server;
		this.gameFXMLPath = gameFXMLPath;
	}

	/**
	 * Loads the resource files from
	 * BASE_WINDOW_FXML_PATH and gameFXMLPath
	 * and inserts the gamePanel into the larger window.
	 * It then shows the completed scene.
	 *
	 * @param stage The application stage that this window will be run on
	 * @throws IOException if a file path does not point to a valid file or if there were issues loading the scene
	 */
	public void start(Stage stage) throws IOException {
		
	}

	/**
	 * Closes the game window and returns the Player to the GameMenu
	 */
	private void endGame() {

	}

	@FXML
	protected void onForfeit() {

	}

	/**
	 * Switches the game state to the opposite players turn.
	 */
	private void switchTurn() {

	}

	/**
	 * Sends the message that is currently in the messageTextField to the server.
	 */
	@FXML
	private void onSendMessage() {

	}

	/**
	 * Receive a package from the server containing the chat history and updates the chatTextField to match.
	 */
	private void updateChat() {

	}

	/**
	 * Open the profile window for the chosen player.
	 *
	 * @param player The selected player, this can either be yourself or your opponent
	 */
	private void viewProfile(User player) {

	}

	@FXML
	protected void onViewPlayerProfile() {
		viewProfile(player);
	}

	@FXML
	protected void onViewOpponentProfile() {
		viewProfile(opponent);
	}

	public User getOpponent() {
		return opponent;
	}
}
