package project.app.games;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.profile.ProfileController;
import project.data.authentication.User;


public class SquareProfileButton extends AbstractController {
    @FXML
    private ImageView profileImageView;
    @FXML private Button profileButton;
    private User user;

    public SquareProfileButton(Stage stage, User user) {
        super(stage, "square-profile-button.fxml");
        this.user = user;
    }

    @Override
    protected void initialize() {
        if (user == null) {
            profileButton.setText("PROFILE");
            return;
        } else {
            profileButton.setText(user.getUsername());
        }
        profileButton.setText(user.getUsername());
		if (user.getCurrentAvatar() != null) {
			profileImageView.setImage(user.getCurrentAvatar().getImage());
		}
    }

    @Deprecated
    public void start() {}

    @FXML
    private void onViewProfile() {
        switchWindow(new ProfileController(getStage(), user));
    }

    public void disable() {
        profileButton.setDisable(true);
    }
}
