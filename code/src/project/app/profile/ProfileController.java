package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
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
import project.data.authentication.FriendsListManager;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProfileController extends ListeningWindowController {
	@FXML private Button backButton;

	@FXML private Label numLossesLabel;
	@FXML private Label numWinsLabel;

	@FXML private Label eloLabel;
	@FXML private Label statusLabel;
	@FXML private Circle statusCircle;
	@FXML private Label usernameLabel;
	@FXML private ImageView profileImageView;
	@FXML private Button logoutButton;
	@FXML private Pane logoutPane;
	@FXML private Button profilesButton;
	@FXML private Button rejectFriendRequestButton;//Only used and only available when viewing another player's profile, and they sent you a friend request
	@FXML private ListView<GameData> gameHistoryListView;
	@FXML private ListView<User> friendsListView;

	private final User user;

	public ProfileController(Stage stage, User user) {
		super(stage, "profile-view.fxml");
		this.user = user;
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

		// Set label values
		eloLabel.setText(Integer.toString(user.getElo(MatchManager.GameType.CHESS) + user.getElo(MatchManager.GameType.CONNECT4) + user.getElo(MatchManager.GameType.TIC_TAC_TOE)));
		numWinsLabel.setText(Integer.toString(user.getWinCount()));
		numLossesLabel.setText(Integer.toString(user.getLossCount()));

		// Set game history list
		ArrayList<GameData> gameHist = user.getGameHistory();
		Collections.reverse(gameHist);

		gameHistoryListView.getItems().addAll(gameHist);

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

		profilesButton.setDisable(false);//Allows the button to register clicks
		rejectFriendRequestButton.setDisable(true);//Prevents this button from registering clicks
		rejectFriendRequestButton.setVisible(false);//Prevents this button from being seen

		// Setup profile button
		if (Client.getUser() == null) {
			profilesButton.setText("Unknown origin");
		} else if (user.equals(Client.getUser())) {
			profilesButton.setText("Edit Profile");
			profilesButton.setOnAction(event -> onEditProfile());
		} else {
			if (Client.getUser().getFriendsList().contains(user)) {
				profilesButton.setText("Remove Friend");
				profilesButton.setOnAction(event -> onRemoveFriend());
			} else if (user.getFriendRequests().contains(Client.getUser().getUserID())) {//If the client user already sent a friend request to the other user
				profilesButton.setText("Pending");
				profilesButton.setDisable(true);//Prevents the button from registering any clicking
			} else if (Client.getUser().getFriendRequests().contains(user)) {//If the other user has sent the client user a friend request
				profilesButton.setText("Accept Friend Request");
				profilesButton.setOnAction(event -> onAddFriend());
				rejectFriendRequestButton.setDisable(false);//Allows the button to register clicks
				rejectFriendRequestButton.setVisible(true);//Allows this button to be seen
				rejectFriendRequestButton.setText("Reject Friend Request");
				rejectFriendRequestButton.setOnAction(event -> onRejectFriendRequest());
			} else {//The client has not sent any friend requests to this user, and the user has not sent any friend requests back
				profilesButton.setText("Add Friend");
				profilesButton.setOnAction(event -> onSendFriendRequest());
			}
		}
	}

	private void setUserComponents() {
		profileImageView.setImage(user.getCurrentAvatar().getImage());

		// Set username
		usernameLabel.setText(user.getUsername());
	}

	@FXML
	void onEditProfile() {
		EditProfileController dialog = new EditProfileController(getStage());
		dialog.showAndWait().ifPresent(response -> {
			if (response) {
				Database.updateUserInfoDB(user);
				setUserComponents();
			}
		});
	}

	@FXML
	void onRejectFriendRequest() {
		profilesButton.setText("Add Friend");
		profilesButton.setOnAction(event -> onSendFriendRequest());
		Client.removeFriendRequest(new Client.FriendRequest(Client.getUser().getUserID(), user.getUserID()));
		FriendsListManager.rejectFriendRequest(Client.getUser(), user);//The client user rejects user's friend request
		rejectFriendRequestButton.setDisable(true);//Prevents this button from registering clicks
		rejectFriendRequestButton.setVisible(false);//Prevents this button from being seen
		// TODO: refresh view if needed (idk I leave this here in case you guys have to refresh the view somehow)
	}

	@FXML
	void onSendFriendRequest() {
		profilesButton.setText("Pending");
		profilesButton.setDisable(true);//Prevents the button from registering any clicking
		Client.sendFriendRequest(new Client.FriendRequest(Client.getUser().getUserID(), user.getUserID()));
		FriendsListManager.sendFriendRequest(user, Client.getUser());//The client user sends a friend request to user
		// TODO: refresh view if needed (idk I leave this here in case you guys have to refresh the view somehow)
	}

	@FXML
	void onAddFriend() {
		profilesButton.setText("Remove Friend");
		profilesButton.setOnAction(event -> onRemoveFriend());
		// TODO: Is the below line of code the proper way to add a friend via the server? If not change it
		Client.sendFriendRequest(new Client.FriendRequest(Client.getUser().getUserID(), user.getUserID()));
		FriendsListManager.acceptFriendRequest(Client.getUser(), user);//The client user accepts the friend request sent by user
		// TODO: refresh view if needed (idk I leave this here in case you guys have to refresh the view somehow)
	}

	@FXML
	void onRemoveFriend() {
		profilesButton.setText("Add Friend");
		profilesButton.setOnAction(event -> onSendFriendRequest());
		FriendsListManager.deleteFriend(Client.getUser(), user);//The client user deletes the user from their friends list
		// TODO: refresh view
	}

	@FXML
	void onLogOut() {

		Client.logoutUser();
		switchWindow(new LogInController(getStage()));
	}

	@FXML
	void onBackButton() {
		switchWindow(new MainMenuController(getStage()));
	}
}
