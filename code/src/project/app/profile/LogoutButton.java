package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.authentication.LogInController;
import project.data.authentication.User;

public class LogoutButton extends AbstractController {
    @FXML private Button logoutButton;

    public LogoutButton(Stage stage) {
        super(stage, "logout-button.fxml");
    }

    @Override
    protected void initialize() {

    }

    @Deprecated
    public void start() {}

    /**
     * Logs the player out of the application and returns them to the login page.
     */
    @FXML
    private void onLogout() {
        // TODO: log the player out
        // TODO: set the player status to offline

        switchWindow(new LogInController(getStage()));
    }
}
