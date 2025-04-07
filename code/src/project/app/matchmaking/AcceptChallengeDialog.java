package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.net.URL;

public class AcceptChallengeDialog extends AbstractDialog<Boolean> {
    private URL resource;
    private User opponent;
    private MatchManager.GameType gameType;
    @FXML private Label profileImage;
    @FXML private Label challengerName;


    public AcceptChallengeDialog(Stage stage, User opponent, MatchManager.GameType game) {
        super(stage, "challengeDialog.fxml");
        this.opponent = opponent;
        this.gameType = game;
        this.profileImage.setGraphic(null);
        this.challengerName.setText(opponent.getUsername());
    }

    @FXML
    private void onAccept() {
        closeAndReturn(Boolean.TRUE);
    }

    @FXML
    private void onDeny() {
        closeAndReturn(Boolean.FALSE);
    }

    private void setResource(String path) {
        this.resource = getClass().getResource(path);
        assert resource != null;
    }

    /**
     * @return The resource path for the FXML file of this controller.
     */
    public URL getResource() {
        return resource;
    }
}