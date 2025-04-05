package project.app.leaderboard;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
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
import project.data.authentication.Database;
import project.data.authentication.User;
import project.data.leaderboard.LeaderboardManager;
import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.util.Observable;
import java.util.stream.Collectors;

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
	@FXML private TableColumn<User, Float> winRateCol;
	@FXML private TableColumn<User, Integer> gamesWoncol;
	@FXML private TableView leaderboardTableView;

	private boolean sortAscending;
	private String sortCol;

	public LeaderboardController(Stage stage) {
		super(stage, "leaderboard.fxml");
		sortAscending = true;
		sortCol = "username";
	}

	@Override
	protected void initialize() {
		// Initialize profile and logout buttons
		profileButton = (Button) new ProfileButton(getStage(), null).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);

		// Ensure that at least one toggle button is selected at all times for the two toggle groups
		// Code was adapted from:
		// https://stackoverflow.com/questions/46835087/prevent-a-toggle-group-from-not-having-a-toggle-selected-java-fx
		gamesFilterGroup.selectedToggleProperty().addListener((obsVal, oldVal, newVal) -> {
			if (newVal == null)
				oldVal.setSelected(true);
		});

		regionFilterGroup.selectedToggleProperty().addListener((obsVal, oldVal, newVal) -> {
			if (newVal == null)
				oldVal.setSelected(true);
		});

		// Load the table
		refreshTable();
	}

	/**
	* Refreshes the table view based on the toggle buttons chosen on the side.
	*/
	@FXML
	protected void refreshTable() {
		leaderboardTableView.getItems().clear();

		// Get all users
		leaderboardTableView.getItems().addAll(Database.readAllUsersFromDB());


		// Update the columns with correct values

		// Username
		usernameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsername()));

		// Elo
		eloCol.setCellValueFactory(cellData -> {
			SimpleObjectProperty<Integer> a = null;
			// Set what to return based on game selected as filter
			if (gamesFilterGroup.getSelectedToggle().equals(allGamesButton)) {
				a = new SimpleObjectProperty<>( new LeaderboardManager().getTotalElo(cellData.getValue()));
			} else if (gamesFilterGroup.getSelectedToggle().equals(ticTacToeButton)){
				a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.TIC_TAC_TOE));
			} else if (gamesFilterGroup.getSelectedToggle().equals(connect4Button)){
				a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.CONNECT4));
			}else if (gamesFilterGroup.getSelectedToggle().equals(chessButton)){
				a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.CONNECT4));
			}
			if (a != null) {
				return a;
			} else {
				return new SimpleObjectProperty<Integer>(0);
			}
		});

		// Win rate
		winRateCol.setCellValueFactory(cellData -> {
			SimpleObjectProperty<Float> a = null;
			User user = cellData.getValue();
			if (gamesFilterGroup.getSelectedToggle().equals(allGamesButton)) {
				a = new SimpleObjectProperty<>( new LeaderboardManager().calculateWinRate(user));
			} else if (gamesFilterGroup.getSelectedToggle().equals(ticTacToeButton)){
				a = new SimpleObjectProperty<>(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.TIC_TAC_TOE, true ));
			} else if (gamesFilterGroup.getSelectedToggle().equals(connect4Button)){
				a = new SimpleObjectProperty<>( new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CONNECT4, true ));
			}else if (gamesFilterGroup.getSelectedToggle().equals(chessButton)){
				a = new SimpleObjectProperty<>( new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CHESS, true ));
			}if (a != null) {
				return a;
			} else {
				return new SimpleObjectProperty<Float>((float) 0.0);
			}
		});

		// Number of games won
		gamesWoncol.setCellValueFactory(cellData -> {
			SimpleObjectProperty<Integer> a = null;
			User user = cellData.getValue();
			if (gamesFilterGroup.getSelectedToggle().equals(allGamesButton)) {
				a = new SimpleObjectProperty<>(user.getWinCount());
			} else if (gamesFilterGroup.getSelectedToggle().equals(ticTacToeButton)){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.TIC_TAC_TOE, false )));
			} else if (gamesFilterGroup.getSelectedToggle().equals(connect4Button)){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CONNECT4, false )));
			}else if (gamesFilterGroup.getSelectedToggle().equals(chessButton)){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CHESS, false )));
			}if (a != null) {
				return a;
			} else {
				return new SimpleObjectProperty<Integer>(0);
			}
		});

		// Sort again after reloading based on sorting chosen via the columns
		leaderboardTableView.sort();
	}


	@FXML
	void onFriendsPressed(ActionEvent event) {
		//TODO once we can (i.e., once i can figure out how to) actually add friends, edit this
	}

	@FXML
	void onGlobalPressed(ActionEvent event) {
		//TODO write something for global
	}


	@FXML
	void onAllGamesPressed(ActionEvent event) {
		refreshTable();
	}

	@FXML
	void onC4Pressed(ActionEvent event) {
		refreshTable();
	}

	@FXML
	void onChessPressed(ActionEvent event) {
		refreshTable();
	}


	@FXML
	void onTTTPressed(ActionEvent event) {
		refreshTable();
	}


@FXML
	void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}

}