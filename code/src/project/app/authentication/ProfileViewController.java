package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import project.data.authentication.User;
import project.data.authentication.ViewProfile;
import project.data.authentication.ProfileDTO;
import project.data.authentication.exceptions.NotLoggedInException;
import project.data.authentication.exceptions.ProfileDataNotFoundException;

public class ProfileViewController extends AbstractController {

    @FXML private Label usernameLabel;
    @FXML private Label emailLabel;
    @FXML private Label passwordLabel;

    private User currentUser;

    // NEW: Inject the logged-in user from the login system
    public void setUser(User user) {
        this.currentUser = user;
        loadProfile();
    }

    private void loadProfile() {
        try {
            ViewProfile viewProfile = new ViewProfile();
            ProfileDTO profile = viewProfile.viewOwnProfile(currentUser);

            usernameLabel.setText(profile.username);
            emailLabel.setText(profile.email);
            passwordLabel.setText("••••••••");

        } catch (NotLoggedInException | ProfileDataNotFoundException e) {
            usernameLabel.setText("Error");
            emailLabel.setText("Login required");
            passwordLabel.setText("-");
        }
    }

    @FXML
    private void onBackToLogin() {
        switchScene("/project/app/authentication/log-in-view.fxml");
    }

    @FXML
    private void onEditProfile() {
        switchScene("/project/app/authentication/edit-profile.fxml");
    }
}
