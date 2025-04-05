package project.app.leaderboard;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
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
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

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



	@FXML private TableColumn<User, Integer> rankCol;
	@FXML private TableColumn<User, String> usernameCol;
	@FXML private TableColumn<User, Integer> eloCol;
	@FXML private TableColumn<User, Integer> winRateCol;
	@FXML private TableColumn<User, Integer> gamesWoncol;




	public LeaderboardController(Stage stage) {
		super(stage, "leaderboard.fxml");
	}

	@Override
	protected void initialize() {
		profileButton = (Button) new ProfileButton(getStage(), null).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);
//		// Username
//		usernameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsername()));
//
//		// Elo
//		eloCol.setCellValueFactory(cellData -> {
//			SimpleObjectProperty<Integer> a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.TIC_TAC_TOE));
//			if (a != null) {
//				return a;
//			} else {
//				return new SimpleObjectProperty<Integer>(0);
//			}
//		});
//		// Win rate
//		//TODO CALCULATE WIN RATE?
//		winRateCol.setCellValueFactory(cellData -> {
//			SimpleObjectProperty<Integer> a = new SimpleObjectProperty<>( cellData.getValue().getWinCount());
//			if (a != null) {
//				return a;
//			} else {
//				return new SimpleObjectProperty<Integer>(0);
//			}
//		});
//		// Number of games won
////		gamesWoncol.setCellValueFactory(cellData -> {
////			SimpleObjectProperty<Integer> a = new SimpleObjectProperty<>( cellData.getValue().getWinCount());
////			if (a != null) {
////				return a;
////			} else {
////				return new SimpleObjectProperty<Integer>(0);
////			}
////		});
//
//		tester();
	}

	@FXML
	void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}

}