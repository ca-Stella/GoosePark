package project.app.profile;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.AbstractController;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;
import project.data.authentication.ProfileAvatar;
import project.data.authentication.User;
/**
 * ProfileSearchResult
 *
 * This class holds a given user's information to be displayed in the profile search.
 *
 * @author Stella Heo
 */
public class ProfileSearchResult extends AbstractController {
	@FXML private ImageView profileImageView;
	@FXML private Label profileName;
	@FXML private HBox resultHBox;
	@FXML private Circle statusCircle;
	@FXML private Label statusLabel;

	private User user;

	public ProfileSearchResult(Stage stage, User user) {
		super(stage, "profile-search-result.fxml");
		this.user = user;
	}

	@Override
	protected void connect() {
		// Display name
		profileName.setText(user.getUsername());
		profileImageView.setImage(user.getCurrentAvatar().getImage());

		// Show login status
		if (user.getLoginStatus()) {
			// If logged in
			statusCircle.setFill(Color.GREEN);
			statusLabel.setText("ONLINE");
		} else {
			statusCircle.setFill(Color.GRAY);
			statusLabel.setText("OFFLINE");
		}
	}
	@FXML
	void onClicked() {
		switchWindow(new ProfileController(getStage(), user));
	}

}
