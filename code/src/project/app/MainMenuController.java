package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import project.app.games.GameSelectMenuController;
import project.app.leaderboard.LeaderboardController;
import project.app.profile.EditProfileController;
import project.app.profile.ProfileButton;
import project.app.authentication.LogoutButton;
import project.app.profile.ProfileSearchController;
import project.app.profile.ProfileController;
import project.data.authentication.User;
import project.net.Client;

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
	@FXML private Pane profilePane;
	@FXML private Button logoutButton;
	@FXML private Pane logoutPane;
	@FXML private Button profileButton;
	@FXML private Button viewLeaderboardButton;
	// get the user from the Client
	private User user;

	public MainMenuController(Stage stage) {
		super(stage, "main-menu.fxml");
		this.user = Client.getUser();

	}

	@Override
	protected void initialize() {
		profileButton = (Button) new ProfileButton(getStage(), user).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);
	}

	/**
	 * Send the user to the game menu window
	 */
	@FXML
	private void onPlayGame() {
		switchWindow(new GameSelectMenuController(getStage()));
	}


	/**
	 * Send the user to the leaderboard window
	 */
	@FXML
	private void onViewLeaderboard() {
		switchWindow(new LeaderboardController(getStage()));
	}

    //TODO: we don't need this because the profile button at the top serves as a way of getting to the profile page
    //TODO: they can also search their name in the search profile if they want too
//	/**
//	 * Send the user to another window to view/edit their profile
//	 */
//	@FXML
//	private void onViewProfile() {
//		//TODO by auth team -> use "switchWindow(new ProfileController(getStage(), user));" but figure out how to pass the User object, "user"
//	}

	/**
	 * Send the user to the profile page
	 */
	@FXML
	private void onSearchProfile() {
		switchWindow(new ProfileSearchController(getStage()));
	}
}
