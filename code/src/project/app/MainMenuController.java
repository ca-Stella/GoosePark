package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import project.data.profile.User;
import project.net.Server;

import java.io.IOException;

public class MainMenuController extends AbstractController {
	private static final String FXML_PATH = "main-menu-view.fxml";
	@FXML public Button playGameButton;
	@FXML public Button logOutButton;
	@FXML public Button profileButton;
	@FXML public Button viewLeaderboardButton;
	private final User user;
	private final Server server;

	public MainMenuController(User user, Server server) {
		super(FXML_PATH);
		this.user = user;
		this.server = server;
	}

	/**
	 * Send the user to the game menu window
	 */
	@FXML
	public void onPlayGame() {

	}

	/**
	 * Return the user to the log in window
	 */
	@FXML
	public void onLogOut() {

	}

	/**
	 * Send the user to their profile window
	 */
	@FXML
	public void onViewProfile() {

	}

	/**
	 * Send the user to the leaderboard window
	 */
	@FXML
	public void onViewLeaderboard() {

	}
}
