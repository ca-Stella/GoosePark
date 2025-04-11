package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.profile.SquareProfileButton;
import project.data.authentication.Database;
import project.data.authentication.GameData;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.io.IOException;

/**
 * GameOverController
 * <p>
 * This class is the controller GUI that appears after a game has concluded, allows the player to see the result of the
 * game as well as view the other players profile and potentially add them as a friend
 *
 * @author Fred Dilger
 */
public class GameOverController extends ListeningWindowController {
	@FXML private Pane clientPane;
	@FXML private Pane opponentPane;
	@FXML private Label clientChange;
	@FXML private Label clientElo;
	@FXML private Label opponentChange;
	@FXML private Label opponentElo;
	@FXML private Label gameResultLabel;
	@FXML private ImageView opponentImageView;
	@FXML private ImageView clientImageView;
	private final GameData gameData;

	/**
	 * Displays the game result to the player as well as the elo that was gained or lost from the match.
	 *
	 * @param gameData the data from the game that was just completed
	 */
	public GameOverController(Stage stage, GameData gameData) {
		super(stage, "game-over.fxml");
		this.gameData = gameData;
	}

	/**
	 * Disable the add friend button if the friend has already been added.
	 */
	@Override
	protected void connect() throws IOException {
		clientPane.getChildren().add((Button) new SquareProfileButton(getStage(), Client.getUser()).load());
		opponentPane.getChildren().add((Button) new SquareProfileButton(getStage(), Database.readUserFromDBWithUID(gameData.getOpponentID())).load());

		try {
			// Show elo by getting GameType from GameType.fromGameID(gameData.getGameID())
			clientElo.setText(String.valueOf(Database.readUserFromDBWithUID(Client.getUser().getUserID()).getElo(MatchManager.GameType.fromGameID(gameData.getGameID()))));
			opponentElo.setText(String.valueOf(Database.readUserFromDBWithUID(gameData.getOpponentID()).getElo(MatchManager.GameType.fromGameID(gameData.getGameID()))));
		} catch (Exception e) {
			System.out.println(e);
		}
		clientChange.setText(String.valueOf(gameData.getChangeInElo()));
		opponentChange.setText(String.valueOf(-1 * gameData.getChangeInElo()));

		gameResultLabel.setText(gameData.getGameResult().name());

		if (gameData.getGameResult() == GameData.GameResult.WIN) {
			// You won!
			opponentImageView.setVisible(false);
			clientImageView.setVisible(true);
			clientChange.setTextFill(Color.GREEN);
			opponentChange.setTextFill(Color.MAROON);

		} else if (gameData.getGameResult()  == GameData.GameResult.DEFEAT) {
			// You lost!
			opponentImageView.setVisible(true);
			clientImageView.setVisible(false);
			opponentChange.setTextFill(Color.GREEN);
			clientChange.setTextFill(Color.MAROON);
		}
	}

	/**
	 * Return the player to the game select menu
	 */
	@FXML
	void onPlayAgain() {
		switchWindow(new GameSelectMenuController(getStage()));
	}

	/**
	 * Return the player to the main menu
	 */
	@FXML
	void onMainMenu() {
		switchWindow(new MainMenuController(getStage()));
	}
}
