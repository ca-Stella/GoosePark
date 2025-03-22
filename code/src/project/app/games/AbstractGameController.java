package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import project.app.AbstractController;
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
public abstract class AbstractGameController extends AbstractController {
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

	/**
	 * @param player the client user
	 * @param opponent the opponent user
	 * @param server the server?
	 * @param gameFXMLPath the name of the FXML file for the game GUI
	 */
	public AbstractGameController(User player, User opponent, Server server, String gameFXMLPath) {
		super("base-window-view.fxml");
		this.player = player;
		this.opponent = opponent;
		this.server = server;
		this.gameFXMLPath = gameFXMLPath;

		// set fxml of the game to reference the game controller
	}

	/**
	 * Attempts to load the game FXML, connect the controller and attach it to the base window.
	 * @throws IOException if there is an error loading the FXML file
	 */
	@Override
	protected void connect() throws IOException {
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
		// this should maybe be in the game logic?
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

	public User getPlayer() {
		return player;
	}

	public User getOpponent() {
		return opponent;
	}
}
