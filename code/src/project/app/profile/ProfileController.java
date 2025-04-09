package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import project.app.ListeningWindowController;
import project.app.MainMenuController;
import project.app.authentication.LogInController;
import project.app.authentication.LogoutButton;
import project.data.authentication.Database;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfileController extends ListeningWindowController {

	@FXML private Button backButton;

	@FXML private Label numLossesLabel;
	@FXML private Label numRankLabel;
	@FXML private Label numWinsLabel;

	@FXML private Label statusLabel;
	@FXML private Circle statusCircle;
	@FXML private Label usernameLabel;
	@FXML private ImageView profileImageView;
	@FXML private Button logoutButton;
	@FXML private Pane logoutPane;
	@FXML private Button profileButton;
	@FXML private ListView<GameData> gameHistoryListView;
	@FXML private ListView<User> friendsListView;

	private final User user;

	public ProfileController(Stage stage, User user) {
		super(stage, "profile-view.fxml");
		this.user = Client.getUser();
	}

	@Override
	protected void connect() throws IOException {
		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);

		setUserComponents();

		// Set game stats
		numWinsLabel.setText(String.valueOf(user.getWinCount()));
		numLossesLabel.setText(String.valueOf(user.getLossCount()));
		//numRankLabel.setText(String.valueOf(user.getRank()));

		// Set status
		if (user.getLoginStatus()) {
			statusLabel.setText("ONLINE");
			statusCircle.setFill(Color.web("#25cd36"));
		} else {
			statusLabel.setText("OFFLINE");
			statusCircle.setFill(Color.web("#888888"));
		}

		// Set game history list
		gameHistoryListView.getItems().setAll(user.getGameHistory());


		// Set friends list
		List<String> friendIDs = user.getFriendsList();
		List<User> friendObjects = new ArrayList<>();

		for (String id : friendIDs) {
			User friend = Database.readUserFromDBWithUID(id);
			if (friend != null) {
				friendObjects.add(friend);
			}
		}

		friendsListView.getItems().setAll(friendObjects);

		// Setup profile button
		if (user.equals(Client.getUser())) {
			profileButton.setText("Edit Profile");
			profileButton.setOnAction(event -> onEditProfile());
		} else {
			if (Client.getUser().getFriendsList().contains(user)) {
				profileButton.setText("Remove Friend");
				profileButton.setOnAction(event -> onRemoveFriend());
			} else {
				profileButton.setText("Add Friend");
				profileButton.setOnAction(event -> onAddFriend());
			}
		}
	}

	private void setUserComponents() {
		profileImageView.setImage(user.getCurrentAvatar().getImage());

		// Set username
		usernameLabel.setText(user.getUsername());
	}

	@FXML
	private void onEditProfile() {
		EditProfileController dialog = new EditProfileController(getStage());
		dialog.showAndWait().ifPresent(response -> {
			if (response) {
				Database.updateUserInfoDB(user);
				setUserComponents();
			}
		});
	}

	@FXML
	private void onAddFriend() {
		profileButton.setText("Remove Friend");
		profileButton.setOnAction(event -> onRemoveFriend());
		Client.sendFriendRequest(new Client.FriendRequest(Client.getUser().getUserID(), user.getUserID()));
		// TODO: update friends list and refresh view if needed
	}

	@FXML
	private void onRemoveFriend() {
		profileButton.setText("Add Friend");
		profileButton.setOnAction(event -> onAddFriend());
		// TODO: remove friend from database and refresh view
	}

	@FXML
	private void onLogOut() {

		Client.logoutUser();
		switchWindow(new LogInController(getStage()));
	}

	@FXML
	void onBackButton() {
		switchWindow(new MainMenuController(getStage()));
	}
}
