package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import project.app.authentication.LogInController;
import project.app.games.GameSelectMenuController;
import project.app.authentication.LogInController;
import project.app.games.GameSelectMenuController;
import project.app.leaderboard.LeaderboardController;
import project.app.profile.ProfileButton;
import project.app.profile.ProfileController;
import project.data.authentication.RegisterUser;
import project.app.authentication.LogInController;
import project.app.games.GameSelectMenuController;
import project.app.leaderboard.LeaderboardController;

/**
 * MainMenuController
 *
 * This class is the controller for the GUI appears after a user has logged in and allows the user to perform on of the
 * various features of this application.
 *
 * @author Fred Dilger
 */
public class MainMenuController extends ListeningWindowController {
	@FXML private Button playGameButton;
	@FXML private Button logOutButton;
	@FXML private Button profileButton;
	@FXML private Button viewLeaderboardButton;
	// get the user from the Client

	public MainMenuController(Stage stage) {
		super(stage, "main-menu.fxml");
	}

	@Override
	protected void initialize() {
		profileButton = (Button) new ProfileButton(getStage(), null).load();
//		profileButton = (Button) new ProfileButton(getStage(), Client.getUser()).load();
	}

	/**
	 * Send the user to the game menu window
	 */
	@FXML
	private void onPlayGame() {
		switchWindow(new GameSelectMenuController(getStage()));
	}

	/**
	 * Return the user to the log in window
	 */
	@FXML
	private void onLogOut() {
		// do log out things? clientManager stuff idk
		switchWindow(new LogInController(getStage()));
	}

	/**
	 * Send the user to the leaderboard window
	 */
	@FXML
	private void onViewLeaderboard() {
		switchWindow(new LeaderboardController(getStage()));
	}
}
