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
import project.app.authentication.LogoutButton;
import project.app.profile.ProfileButton;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.net.Client;
import project.data.authentication.exceptions.UsernameIsInDatabaseException;
import project.data.leaderboard.LeaderboardManager;
import project.data.matchmaking.MatchManager;
import project.net.Client;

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
	@FXML private Label statusLabel;
	@FXML private ToggleButton ticTacToeButton;
	@FXML private TableColumn<User, Integer> rankCol;
	@FXML private TableColumn<User, String> usernameCol;
	@FXML private TableColumn<User, Integer> eloCol;
	@FXML private TableColumn<User, Float> winRateCol;
	@FXML private TableColumn<User, Integer> gamesWoncol;
	@FXML private TableView leaderboardTableView;
	@FXML private ToggleGroup sortFilterGroup;

	@FXML private ToggleButton eloButton;
	@FXML private ToggleButton winRateButton;
	@FXML private ToggleButton winButton;
	@FXML private Button sortOrderButton;

	private LeaderboardManager ldb;
	private ArrayList<User> leaderboard;
	private boolean sortDescending;

	private MatchManager.GameType gameType;
	public LeaderboardController(Stage stage) {
		super(stage, "leaderboard.fxml");
		this.ldb = new LeaderboardManager();
		this.leaderboard = new ArrayList<>();
		this.gameType = null;
		this.sortDescending = true;
	}

	@Override
	protected void connect() {
		// Initialize profile and logout buttons
		profileButton = (Button) new ProfileButton(getStage(), Client.getUser()).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);

		ldb.createNormalLeaderboard();
		// Set descending true
		ldb.setDescendingTrue();

		// sort by elo
		ldb.sortLeaderboardByElo(gameType);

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


		sortFilterGroup.selectedToggleProperty().addListener((obsVal, oldVal, newVal) -> {
			if (newVal == null)
				oldVal.setSelected(true);
		});


		// Set up tableview with cell value factory so that we have columns with correct values

		// Default sorting
		leaderboardTableView.getSortOrder().add(usernameCol);

		// Add rankCol
//		rankCol.setCellValueFactory(cellData -> {
//			SimpleObjectProperty<Integer> a = null;
//			if (sortDescending) {
//// Set what to return based on game selected as filter
//				a = new SimpleObjectProperty<>(leaderboardTableView.getItems().indexOf(cellData.getValue()) + 1);
//			} else {
//				a = new SimpleObjectProperty<>(leaderboard.size() - leaderboardTableView.getItems().indexOf(cellData.getValue()) - 1);
//			}
//			return a;
//		});

		// Username
		usernameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsername()));

		// Elo
		eloCol.setCellValueFactory(cellData -> {
			SimpleObjectProperty<Integer> a = null;
			// Set what to return based on game selected as filter
			if (allGamesButton.isSelected()) {
				a = new SimpleObjectProperty<>( new LeaderboardManager().getTotalElo(cellData.getValue()));
			} else if (ticTacToeButton.isSelected()){
				a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.TIC_TAC_TOE));
			} else if (connect4Button.isSelected()){
				a = new SimpleObjectProperty<>( cellData.getValue().getElo(MatchManager.GameType.CONNECT4));
			} else if (chessButton.isSelected()){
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
			if (allGamesButton.isSelected()) {
				a = new SimpleObjectProperty<>( new LeaderboardManager().calculateWinRate(user));
			} else if (ticTacToeButton.isSelected()){
				a = new SimpleObjectProperty<>(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.TIC_TAC_TOE, true ));
			} else if (connect4Button.isSelected()){
				a = new SimpleObjectProperty<>( new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CONNECT4, true ));
			}else if (chessButton.isSelected()){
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
			if (allGamesButton.isSelected()) {
				a = new SimpleObjectProperty<>(user.getWinCount());
			} else if (ticTacToeButton.isSelected()){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.TIC_TAC_TOE, false )));
			} else if (connect4Button.isSelected()){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CONNECT4, false )));
			}else if (chessButton.isSelected()){
				a = new SimpleObjectProperty<>( Math.round(new LeaderboardManager().calculateGameHistory(user, MatchManager.GameType.CHESS, false )));
			}if (a != null) {
				return a;
			} else {
				return new SimpleObjectProperty<Integer>(0);
			}
		});

		// Load the table
		refreshTable();
	}

	/**
	* Refreshes the table view based on the toggle buttons chosen on the side.
	*/
	@FXML
	protected void refreshTable() {
		// Sort the leaderboard
		if (winButton.isSelected()) {
			ldb.sortLeaderboardByWins(gameType);
		} else if (winRateButton.isSelected()) {
			ldb.sortLeaderboardByWinRate(gameType);
		} else {
			// Default: sort by elo
			ldb.sortLeaderboardByElo(gameType);
		}


		leaderboard = ldb.getLeaderboardUsers();

		leaderboardTableView.getItems().clear();

		// If ArrayList is empty, set status label
		if (leaderboard.isEmpty()) {
			statusLabel.setText("There is no user to display!");
		} else {
			// clear status label
			statusLabel.setText(" ");

			// Get array list of users relevant to the options chosen, and add them to the table
			leaderboard = ldb.getLeaderboardUsers();
			leaderboardTableView.getItems().addAll(leaderboard);
		}


//		// Sort again after reloading based on sorting chosen via the columns
//		leaderboardTableView.sort();
	}


	@FXML
	void onFriendsPressed(ActionEvent event) {
		ldb.createFriendsLeaderboard();
		refreshTable();
	}

	@FXML
	void onGlobalPressed(ActionEvent event) {
		// Get all users
		ldb.createNormalLeaderboard();
		refreshTable();
	}


	@FXML
	void onAllGamesPressed(ActionEvent event) {
		gameType = null;
		refreshTable();
	}

	@FXML
	void onC4Pressed(ActionEvent event) {
		gameType = MatchManager.GameType.CONNECT4;
		refreshTable();
	}

	@FXML
	void onChessPressed(ActionEvent event) {
		gameType = MatchManager.GameType.CHESS;
		refreshTable();
	}


	@FXML
	void onTTTPressed(ActionEvent event) {
		gameType = MatchManager.GameType.TIC_TAC_TOE;
		refreshTable();
	}

	@FXML
	void onEloPressed(ActionEvent event) {
		ldb.sortLeaderboardByElo(gameType);
		refreshTable();

	}

	@FXML
	void onWinPressed(ActionEvent event) {
		ldb.sortLeaderboardByWins(gameType);
		refreshTable();

	}

	@FXML
	void onWinRatePressed(ActionEvent event) {
		ldb.sortLeaderboardByWinRate(gameType);
		refreshTable();

	}

    @FXML
	private void onSortPressed() {
		if (sortDescending) {
			sortDescending = true;
			ldb.setAscendingTrue();
			sortOrderButton.setText("▼");
		} else {
			sortDescending = false;
			ldb.setDescendingTrue();
			sortOrderButton.setText("▲");
		}
		refreshTable();

	}

    @FXML
	void onBackButton() {
		// Load main menu controller
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}


}