package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.authentication.LogInController;
import project.app.games.GameSelectMenuController;
import project.app.authentication.LogInController;
import project.app.games.GameSelectMenuController;
import project.app.leaderboard.LeaderboardController;
import project.app.profile.ProfileButton;
import project.app.profile.ProfileController;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.net.Server;

import java.io.IOException;

/**
 * MainMenuController
 *
 * This class is the controller for the GUI appears after a user has logged in and allows the user to perform on of the
 * various features of this application.
 *
 * @author Fred Dilger
 */
public class MainMenuController extends AbstractController {
	@FXML private Button playGameButton;
	@FXML private Button logOutButton;
	@FXML private Button profileButton;
	@FXML private ImageView profileImageView;
	@FXML private Label profileLabel;
	@FXML private Button viewLeaderboardButton;
	// get the user from the Client

	public MainMenuController(Stage stage) {
		super(stage, "main-menu.fxml");
	}

	@Override
	protected void connect() {
//		profileButton = (Button) new ProfileButton(getStage(), Client.getUser()).load();
	}

	/**
	 * Send the user to the game menu window
	 */
	@FXML
	private void onPlayGame() {
		//TODO initialize anything needed
		GameSelectMenuController gameSelectMenuController = new GameSelectMenuController(getStage());
		gameSelectMenuController.start();
	}

	/**
	 * Return the user to the log in window
	 */
	@FXML
	private void onLogOut() {
		//TODO insert logout-button
		//TODO ANYTHING

        // do log out things? clientManager stuff idk
        LogInController logInController = new LogInController(getStage());
        logInController.start();
	}

	/**
	 * Send the user to their profile window
	 */
	@FXML
	private void onViewProfile() {
		User dummyUser = RegisterUser.registerAccount("HONK", "honk@honk.ca", "honk honk");
		ProfileController profileController = new ProfileController(getStage(), dummyUser);
		profileController.start();

	}

	/**
	 * Send the user to the leaderboard window
	 */
	@FXML
	private void onViewLeaderboard() {
		LeaderboardController leaderboardController = new LeaderboardController(getStage());
		leaderboardController.start();
	}
}
