package project.app.leaderboard;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.AbstractController;
import project.data.authentication.User;

import java.io.IOException;
import java.util.ArrayList;

public class LeaderboardController extends ListeningWindowController {
public class LeaderboardController extends AbstractController {
	@FXML private TableView<User> leaderboardTable;
	@FXML private TableColumn<User, String> usernameColumn;
	@FXML private TableColumn<User, Integer> eloColumn;
	@FXML private TableColumn<User, Integer> winsColumn;
	@FXML private TableColumn<User, Double> winRateColumn;

	@FXML private ComboBox<String> gameTypeComboBox;
	@FXML private ComboBox<String> limitComboBox;
	@FXML private ComboBox<String> sortByComboBox;

	@FXML private TextField searchField;
	@FXML private Button searchButton;
	@FXML private Button refreshButton;
	@FXML private ToggleButton friendsOnlyToggle;

	private ObservableList<User> leaderboardData = FXCollections.observableArrayList();
	private String currentGameType = "Chess";
	private int currentLimit = 100;
	private String currentSortColumn = "elo";
	private boolean currentSortAscending = false;

	public LeaderboardController(Stage stage) {
		super(stage, "/fxml/leaderboard/LeaderboardView.fxml");
	}

	/**
	 * Connects and initializes UI components after FXML loading
	 * Overrides parent connect method instead of using initialize
	 */
	@Override
	protected void connect() throws IOException {
		// Set up table columns
		// usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
		// eloColumn.setCellValueFactory(new PropertyValueFactory<>("elo"));
		// winsColumn.setCellValueFactory(new PropertyValueFactory<>("wins"));
		// winRateColumn.setCellValueFactory(new PropertyValueFactory<>("winRate"));

		// Set up leaderboard table with data
		leaderboardTable.setItems(leaderboardData);

		// Set up game type filter
		gameTypeComboBox.getItems().addAll("Chess", "TicTacToe", "Connect4");
		gameTypeComboBox.setValue("Chess");

		// Set up limit combo box
		limitComboBox.getItems().addAll("Top 10", "Top 50", "Top 100", "All");
		limitComboBox.setValue("Top 100");

		// Set up sort by combo box
		sortByComboBox.getItems().addAll("Elo", "Wins", "Win Rate");
		sortByComboBox.setValue("Elo");

		// Set up buttons
//		searchButton.setOnAction(e -> onSearchPlayer());
//		refreshButton.setOnAction(e -> onRefreshLeaderboard());
//		friendsOnlyToggle.setOnAction(e -> onToggleFriendsOnly());
//
//		// Set up combo box handlers
//		gameTypeComboBox.setOnAction(e -> onGameTypeSelected());
//		limitComboBox.setOnAction(e -> onLimitSelected());
//		sortByComboBox.setOnAction(e -> onSortBySelected());

		// Double click handler for player details
		leaderboardTable.setOnMouseClicked(event -> {
			if (event.getClickCount() == 2) {
				User selectedPlayer = leaderboardTable.getSelectionModel().getSelectedItem();
				if (selectedPlayer != null) {
//					onShowPlayerDetails(selectedPlayer);
				}
			}
		});

		// Load initial data
		loadTopPlayersByElo(currentLimit);
	}


	/**
	 * Fetches and displays top players ranked by ELO score
	 *
	 * @param limit Maximum number of players to display (e.g., top 10, top 100)
	 */
	public void loadTopPlayersByElo(int limit) {
		// TODO:
		// - Retrieve top players from database/service
		// - Sort players by ELO in descending order
		// - Update table view with results
	}

	/**
	 * Fetches and displays top players ranked by win count
	 *
	 * @param limit Maximum number of players to display
	 */
	public void loadTopPlayersByWins(int limit) {
		// TODO:
		// - Retrieve players from database/service
		// - Sort players by win count in descending order
		// - Update table view with results
	}

	/**
	 * Filters leaderboard based on game type
	 *
	 * @param gameType Type of game to filter (e.g., "chess", "tictactoe", "connect4")
	 */
	public void filterLeaderboardByGame(String gameType) {
		// TODO:
		// - Filter current leaderboard data by specified game type
		// - Update table view to show only relevant players
	}

	/**
	 * Filters leaderboard based on friends
	 *
	 * @param friendsList the friendsList of the user to filer
	 */
	public void filterLeaderboardByFriends(ArrayList<Integer> friendsList) {
		// TODO:
		// - Filter current leaderboard data by friends in the friendsList
		// - Update table view to show only relevant players
	}

	/**
	 * Searches for a specific player in the leaderboard
	 *
	 * @param username Username to search for
	 */
	public void searchPlayer(String username) {
		// TODO:
		// - Search through leaderboard data
		// - Highlight or filter to show matching player(s)
		// - Handle cases where player is not found
	}

	/**
	 * Refreshes the leaderboard data
	 * Typically called to get the most up-to-date rankings
	 */
	public void refreshLeaderboard() {
		// TODO:
		// - Reload leaderboard data from source
		// - Update UI with latest rankings
	}

	// up to the leaderboard team to fill out
	// use switchWindow() !
	/**
	 * Handles user interaction to change leaderboard sorting
	 *
	 * @param sortColumn Column to sort by (e.g., "elo", "wins", "winrate")
	 * @param ascending Whether to sort in ascending or descending order
	 */
	public void changeSorting(String sortColumn, boolean ascending) {
		// TODO:
		// - Implement sorting logic for different columns
		// - Update table view to reflect new sorting
	}

	/**
	 * Handles navigation or additional details about a selected player
	 *
	 * @param username Username of the selected player
	 */
	public void showPlayerDetails(String username) {
		// TODO:
		// - Open a detailed view for the selected player
		// - Display additional statistics
		// - Potentially navigate to player profile
	}

}
