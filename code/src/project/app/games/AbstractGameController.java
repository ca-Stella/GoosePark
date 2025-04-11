package project.app.games;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.ChatController;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.profile.ProfileButton;
import project.app.profile.ProfileController;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Server;

import java.io.IOException;
import java.net.URL;

/**
 * AbstractGameController
 * <p>
 * This class is the controller for the GUI that is surrounding the game, including the chat box, forfeit option
 * and viewing your and the opponents profile.
 *
 * @author Fred Dilger
 */
public abstract class AbstractGameController extends ListeningWindowController {
	@FXML private Pane gamePane;
	@FXML private Pane chatPane;
	@FXML private Pane profilePane;
	@FXML private Button opponentProfileButton;
	@FXML private Button forfeitButton;
	@FXML private Button sendMessageButton;

	private final User opponent;
	private final Match match;
	private User currentPlayer;
	private URL gameResource;

	/**
	 * @param match        The game match
	 * @param gameFXMLPath the name of the FXML file for the game GUI
	 */
	public AbstractGameController(Stage stage, String gameFXMLPath, Match match) {
		super(stage, "game-view.fxml", AbstractGameController.class);
		this.match = match;
		this.currentPlayer = match.getStartingPlayer();
		this.opponent = match.getPlayer(0).equals(Client.getUser()) ? match.getPlayer(1) : match.getPlayer(0);
		setGameResource(gameFXMLPath);
		Client.addObserver(this);
	}

	/**
	 * Attempts to load the game FXML, connect the controller and attach it to the base window.
	 * As well as insert an instance of Chat into the window.
	 */
	@Override
	protected void connect() throws IOException {
		FXMLLoader gameLoader = new FXMLLoader(gameResource);
		gameLoader.setController(this);
		gamePane.getChildren().add(gameLoader.load());
		initialize();

		ChatController chatController = new ChatController(getStage(), opponent.getUserID());
		chatPane.getChildren().add((Node) chatController.load());

		opponentProfileButton = (Button) new ProfileButton(getStage(), opponent).load();
		profilePane.getChildren().add(opponentProfileButton);

		opponentProfileButton.setDisable(true);
	}

	/**
	 * If the child class needs to connect components this method should be overridden
	 * Intializes extra components after the parent controller has been loaded.
	 */
	protected abstract void initialize();

	/**
	 * Listening for a GameData object indicating that the match has ended.
	 * Children overriding this method MUST call super.update() as they need to know if the
	 * game has ended.
	 *
	 * @param message The message data object
	 */
	@Override
	public void update(Message message) {
		if (message.type == MessageType.END_GAME) {
			GameData data = (GameData) message.data;
			switchWindow(new GameOverController(getStage(), data));
		}
	}

	/**
	 * This method is called when the game has reached an end game condition.
	 *
	 * @param winner The user that has won the game, null if there is a tie.
	 */
	protected void endGame(User winner) {
		if (winner == null) {
			Client.endGame(match.getGameID(), null);
			return;
		}
		Client.endGame(match.getGameID(), winner.getUserID());
	}

	@FXML
	void onForfeit() {
		endGame(opponent);
	}

	/**
	 * Switches the game state to the opposite players turn.
	 */
	protected void switchTurn() {
		if (currentPlayer.equals(opponent)) {
			currentPlayer = Client.getUser();
		} else {
			currentPlayer = opponent;
		}
	}

	public boolean isPlayersTurn() {
		return !currentPlayer.equals(opponent);
	}

	private void setGameResource(String path) {
		this.gameResource = this.getClass().getResource(path);
		assert gameResource != null;
	}

	public URL getGameResource() {
		return gameResource;
	}

	public User getOpponent() {
		return opponent;
	}

	public String getGameID() {
		return match.getGameID();
	}

	public Match getMatch() {
		return match;
	}
}
