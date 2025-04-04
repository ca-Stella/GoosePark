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
import project.app.MainMenuController;
import project.app.profile.ProfileController;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Client;
import project.net.RequestType;
import project.net.Server;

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
public abstract class AbstractGameController extends AbstractController {
	@FXML private Pane gamePane;
	@FXML private Pane chatPane;
	@FXML private Button playerProfileButton;
	@FXML private Button opponentProfileButton;
	@FXML private Button forfeitButton;
	@FXML private Button sendMessageButton;

	@FXML private TextField messageTextField;
	private final User player;
	private final User opponent;
	private URL gameResource;
	private User currentPlayer;
	private String gameID;

	/**
	 * @param player the client user
	 * @param opponent the opponent user
	 * @param gameFXMLPath the name of the FXML file for the game GUI
	 */
	public AbstractGameController(Stage stage, User initialPlayer, User player, User opponent, String gameFXMLPath) {
		super(stage, "game-view.fxml", AbstractGameController.class);
		this.player = player;
		this.opponent = opponent;
		this.currentPlayer = initialPlayer;
		setGameResource(gameFXMLPath);

		// set fxml of the game to reference the game controller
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
		initialize();

		ChatController chatController = new ChatController(getStage());
		chatPane.getChildren().add((Node) chatController.load());
	}

	protected void initialize() {}

	/**
	 * Closes the game window and returns the Player to the GameMenu
	 */
	protected void endGame(User winner) {
		GameData playerData;
		GameData opponentData;
		if (winner.equals(player)) {
			playerData = new GameData(GameData.GameResult.WIN, gameID, 0, opponent.getUserID());
			opponentData = new GameData(GameData.GameResult.DEFEAT, gameID, 0, player.getUserID());
		} else {
			playerData = new GameData(GameData.GameResult.DEFEAT, gameID, 0, opponent.getUserID());
			opponentData = new GameData(GameData.GameResult.WIN, gameID, 0, player.getUserID());
		}

//		Client.addGameToUserHistory(player, playerData);
//		Client.addGameToUserHistory(opponent, opponentData);
//		Client.sendRequestToServer(null, MessageType.END_GAME);
		closeGame();
	}

	private void closeGame() {
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}

	@FXML
	protected void onForfeit() {
		endGame(opponent);
	}

	/**
	 * Switches the game state to the opposite players turn.
	 */
	protected void switchTurn() {
		if (currentPlayer == player) {
			currentPlayer = opponent;
		} else {
			currentPlayer = player;
		}
	}

	/**
	 * Open a new profile window for the chosen player.
	 *
	 * @param player The selected player, this can either be yourself or your opponent
	 */
	private void viewProfile(User player) {
		ProfileController profileController = new ProfileController(getStage(), player);
		StackPane profilePane = new StackPane((Node) profileController.load());

		chatPane.getChildren().add(profilePane);
		chatPane.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {chatPane.getChildren().remove(profilePane);});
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
	public User getCurrentPlayer() {
		return currentPlayer;
	}

	public boolean isPlayersTurn() {
		return currentPlayer == player;
	}

	private void setGameResource(String path) {
		this.gameResource = this.getClass().getResource(path);
		assert gameResource != null;
	}

	public URL getGameResource() {
		return gameResource;
	}
}
