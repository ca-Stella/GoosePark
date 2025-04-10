package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.User;

public class SquareProfileButton extends AbstractController {
    @FXML private ImageView profileImageView;
    @FXML private Button profileSquareButton;
    private User user;

    public SquareProfileButton(Stage stage, User user) {
        super(stage, "square-profile-button.fxml");
        this.user = user;
    }

    @Override
    protected void connect() {
        if (user == null) {
            profileSquareButton.setText("PROFILE");
            return;
        } else {
            profileSquareButton.setText(user.getUsername());
        }
        if (user.getCurrentAvatar() != null) {
                profileImageView.setImage(user.getCurrentAvatar().getImage());
        }
        profileSquareButton.setFont(Font.font("Doctor Soos Bold", 20));
    }

    @Deprecated
    public void start() {}

    @FXML
    private void onViewProfile() {
        System.out.println("Clickity click clack");
        switchWindow(new ProfileController(getStage(), user));
    }

    public void disable() {
        profileSquareButton.setDisable(true);
    }
}
