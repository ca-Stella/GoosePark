package project.app.matchmaking;

import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.User;

import java.util.ArrayList;

public class ChallengePlayerController extends AbstractController {
	public ChallengePlayerController(Stage stage) {
		super(stage, "");
	}

	/**
	 * Initializes the challenge player view
	 * Called when the challenge player scene is first loaded
	 */
	public void initialize() {
		// TODO: Set up initial challenge player view
		// - Load FXML
		// - Set up UI components
		// - Configure initial state
	}

	/**
	 * Loads the player's friends list to display as potential opponents
	 *
	 * @param user Current user whose friends list should be loaded
	 */
	public void loadFriendsList(User user) {
		// TODO:
		// - Retrieve friends list from user profile
		// - Populate UI with friend entries
		// - Show online status if available
	}
}