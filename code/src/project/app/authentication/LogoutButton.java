package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.LogInUser;
import project.net.Client;

public class LogoutButton extends AbstractController {
    @FXML private Button logoutButton;

    public LogoutButton(Stage stage) {
        super(stage, "logout-button.fxml");
    }

    @Override
    protected void connect() {}

    @Deprecated
    public void start() {}

    /**
     * Logs the player out of the application and returns them to the login page.
     */
    @FXML
    private void onLogout() {
        Client.logoutUser();
        Client.getUser().logOut();

        switchWindow(new LogInController(getStage()));
    }
}
