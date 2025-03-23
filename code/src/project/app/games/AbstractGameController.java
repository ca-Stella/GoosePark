package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import project.app.AbstractController;
import project.data.authentication.User;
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
	@FXML private Pane gamePane;
	@FXML private Button playerProfileButton;
	@FXML private Button opponentProfileButton;
	@FXML private Button forfeitButton;
	@FXML private Button sendMessageButton;

	@FXML private TextField messageTextField;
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
	 * As well as insert an instance of Chat into the window.
	 * @throws IOException if there is an error loading any FXML file.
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
	 * Open a new profile window for the chosen player.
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
