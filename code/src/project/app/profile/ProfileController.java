package project.app.profile;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.ListeningWindowController;
import project.app.profile.LogoutButton;
import project.app.authentication.EditProfileController;
import project.app.authentication.LogInController;
import project.data.authentication.GameData;
import project.app.authentication.EditProfileController;
import project.app.authentication.LogInController;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.net.Client;

public class ProfileController extends ListeningWindowController {

	@FXML private Button backButton; //TODO - GUI (will insert and change later)

	@FXML private Label numLossLabel; // TODO label to edit with number of losses

	@FXML private Label numRankLabel; // TODO label to edit with rank number

	@FXML private Label numWinsLabel; // TODO label to edit with number of wins


	@FXML private Label statusLabel;
	@FXML private Circle statusCircle;
	@FXML private Label usernameLabel;
	@FXML private ImageView profileImageView;
	@FXML private Button logoutButton;
	@FXML private Pane logoutPane;
	@FXML private Button profileButton;
	@FXML private ListView<GameData> gameHistoryListView;
	@FXML private ListView<User> friendsListView;

	private final User user; // doesn't have to be the client so this is required

	public ProfileController(Stage stage, User user) {
		super(stage, "profile-view.fxml");
		this.user = user;
	}

	@Override
	protected void initialize() {

		logoutButton = (Button) new LogoutButton(getStage()).load();
		logoutPane.getChildren().add(logoutButton);
		/* TODO:
		 * set the username
		 * set the status // this will have to be checked periodically to be up to date
		 * set the profile picture // rn the user doesn't have this so don't worry about it rn
		 * set the game history view
		 * set the friends list view
		 */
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

	@FXML
	private void onEditProfile() {
		switchWindow(new EditProfileController(getStage()));
	}

	@FXML
	private void onAddFriend() {
		profileButton.setText("Remove Friend");
		profileButton.setOnAction(event -> onRemoveFriend());
		// TODO: add the friend to friends list and update the database and refresh the friendsListView
	}

	@FXML
	private void onRemoveFriend() {
		profileButton.setText("Add Friend");
		profileButton.setOnAction(event -> onAddFriend());
		// TODO: remove the friend from friends list and update the database and refresh the friendsListView
	}

	@FXML
	private void onLogOut() {
		// TODO: set the player status to offline
		Client.logoutUser();

	}

	//TODO GUI - will delete later
	@FXML
	void onBackButton() {

	}
}
