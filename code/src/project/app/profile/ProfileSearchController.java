package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.authentication.LogoutButton;
import project.data.authentication.Database;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import java.util.ArrayList;

/**
 * ProfileSearchController
 *
 * This class is the controller for the search that allows users to search for other player's profile.
 *
 * @author Stella Heo
 */
public class ProfileSearchController extends ListeningWindowController {
	@FXML private Button backButton;

	@FXML private Pane logoutPane;

	@FXML private AnchorPane profilePane;

	@FXML private TextField searchProfileTextField;

	@FXML private AnchorPane searchResultAnchorPane;
	@FXML private VBox searchResultVBox;
	@FXML private Button logoutButton;
	@FXML private Button profileButton;
	private ArrayList<HBox> matchingUserResults;
	ArrayList<User> users;


	public ProfileSearchController(Stage stage, User user) {
		super(stage, "profile-search.fxml");
//		this.user = user;
		matchingUserResults = new ArrayList<>();
	}

	public ProfileSearchController(Stage stage) {
        super(stage, "profile-search.fxml");
		matchingUserResults = new ArrayList<>();

	}

	@Override
	protected void connect() {
		// Read all users once
		users = Database.readAllUsersFromDB();

		// Add profile button and logout button to scene
		profileButton = (Button) new ProfileButton(getStage(), Client.getUser()).load();
		profilePane.getChildren().add(profileButton);
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);

		// Initialize profile search list to have all users
		onSearched(null);
	}

	/**
	 * At every key released, search the list from the database for matching usernames.
	 * */
	@FXML
	void onSearched(KeyEvent event) {
		// regular expression matching code was adapted from:
		// https://www.w3schools.com/java/java_regex.asp
		matchingUserResults = new ArrayList<>();
		Pattern pattern = Pattern.compile(".*("+searchProfileTextField.getText()+").*", Pattern.CASE_INSENSITIVE);
		for (User user : users) {
			Matcher matcher = pattern.matcher(user.getUsername());
			if (matcher.matches()) {
				// If there is a match, create profile search result
				ProfileSearchResult res = new ProfileSearchResult(getStage(), user);
				HBox resHBox = (HBox) res.load();
				matchingUserResults.add(resHBox);
			}
		}
		updateResultPane();
	}

/**
 * Updates the search result pane to have the search result HBox.
* */
	@FXML
	private void updateResultPane() {
		searchResultVBox.getChildren().clear();
		for (HBox userResult : matchingUserResults ) {
			searchResultVBox.getChildren().add(userResult);
		}
	}

	/**
	 * Returns to main menu.
	 * */
	@FXML
	void onBack(ActionEvent event) {
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}



}
