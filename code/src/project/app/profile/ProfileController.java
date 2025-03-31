package project.app.profile;

import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.User;

public class ProfileController extends AbstractController {
	private final User user; // doesn't have to be the client so this is required

	public ProfileController(Stage stage, User user) {
		super(stage, "profile-view.fxml");
		this.user = user;
	}

	// up to the authentication team to fill out ? maybe
}
