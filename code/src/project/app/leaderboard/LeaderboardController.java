package project.app.leaderboard;

import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.AbstractController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import project.app.MainMenuController;
import project.app.profile.LogoutButton;
import project.app.profile.ProfileButton;

public class LeaderboardController extends ListeningWindowController {

	// up to the leaderboard team to fill out
	@FXML private ToggleButton allGamesButton;

	@FXML private Button backButton;
	@FXML private ToggleButton chessButton;
	@FXML private ToggleButton connect4Button;

	@FXML private ToggleButton friendsButton;

	@FXML private ToggleButton globalButton;

	@FXML private ToggleGroup gamesFilterGroup;

	@FXML private ToggleGroup regionFilterGroup;
	@FXML private Pane profilePane;
	@FXML private Button logoutButton;
	@FXML private Pane logoutPane;
	@FXML private Button profileButton;

	@FXML private ImageView profileImageView;

	@FXML private Label profileLabel;

	@FXML private Button refreshButton;

	@FXML private ToggleButton ticTacToeButton;

	public LeaderboardController(Stage stage) {
		super(stage, "leaderboard.fxml");
	}

	@Override
	protected void initialize() {
		profileButton = (Button) new ProfileButton(getStage(), null).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);
	}

	@FXML
	void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}

}
