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
import project.net.Observer;
import project.net.Client;

import java.io.IOException;
import java.net.URL;

/**
 * AbstractGameController
 *
 * This class is the controller for the GUI that is surrounding the game, including the chat box, forfeit option
 * and viewing your and the opponents profile.
 *
 * @author Fred Dilger
 */
public abstract class AbstractGameController extends ListeningWindowController implements Observer {
	@FXML private Pane gamePane;
	@FXML private Pane chatPane;
	@FXML private Button playerProfileButton;
	@FXML private Button opponentProfileButton;
	@FXML private Button forfeitButton;
	@FXML private Button sendMessageButton;

//	private final User player; get client player from the client
	private final User opponent;
	private final String gameID;
	private User currentPlayer;
	private URL gameResource;

	/**
	 * @param opponent the opponent user
	 * @param gameFXMLPath the name of the FXML file for the game GUI
	 */
	public AbstractGameController(Stage stage, String gameFXMLPath, String gameID, User initialPlayer, User opponent) {
		super(stage, "game-view.fxml", AbstractGameController.class);
		this.gameID = gameID;
		this.opponent = opponent;
		this.currentPlayer = initialPlayer;
		setGameResource(gameFXMLPath);
//		Client.addObserver(this);
	}

	/**
	 * Attempts to load the game FXML, connect the controller and attach it to the base window.
	 * As well as insert an instance of Chat into the window.
	 * @throws IOException if there is an error loading any FXML file.
	 */
	@Override
	protected void connect() throws IOException {
		FXMLLoader gameLoader = new FXMLLoader(gameResource);
		gameLoader.setController(this);
		gamePane.getChildren().add(gameLoader.load());

		ChatController chatController = new ChatController(getStage());
		chatPane.getChildren().add((Node) chatController.load());

		playerProfileButton = (Button) new ProfileButton(getStage(), null).load();
		playerProfileButton.setDisable(true);
		opponentProfileButton = (Button) new ProfileButton(getStage(), opponent).load();
		opponentProfileButton.setDisable(true);
	}

	/**
	 * If the child class need to initialize components it should override this method.
	 */
	protected void initialize() {

	}

	/**
	 * Listening for a GameData object indicating that the match has ended.
	 * Children overriding this method MUST call super.update() as they need to know if the
	 * game has ended.
	 *
	 * @param object The message data object
	 */
	@Override
	public void update(Object object) {
		// DO NOT call super.update() here as this will listen for challenge requests which would be bad.
		if (object instanceof GameData data) {
			switchWindow(new GameOverController(getStage(), data));
		}
	}

	protected void endGame(User winner) {
//		Client.endGame(winner, gameID);
	}

	@FXML
	private void onForfeit() {
		endGame(opponent);
	}

	/**
	 * Switches the game state to the opposite players turn.
	 */
	private void switchTurn() {
		if (currentPlayer.equals(opponent)) {
//			currentPlayer = Client.getUser();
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

	public String getGameID() {
		return gameID;
	}
}
