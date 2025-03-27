package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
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
	private static final String FXML_PATH = "main-menu.fxml";
	@FXML private Button playGameButton;
	@FXML private Button logOutButton;
	@FXML private Button profileButton;
	@FXML private ImageView profileImageView;
	@FXML private Label profileLabel;
	@FXML private Button viewLeaderboardButton;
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
	private void onPlayGame() {

	}

	/**
	 * Return the user to the log in window
	 */
	@FXML
	private void onLogOut() {

	}

	/**
	 * Send the user to their profile window
	 */
	@FXML
	private void onViewProfile() {

	}

	/**
	 * Send the user to the leaderboard window
	 */
	@FXML
	private void onViewLeaderboard() {

	}
}
