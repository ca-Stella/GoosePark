package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import javafx.scene.image.ImageView;

import java.net.URL;

public class AcceptChallengeDialog extends AbstractDialog<Boolean> {
    private URL resource;
    @FXML private ImageView profileImage;
    @FXML private Label challengerName;
    @FXML private Label gameName;


    public AcceptChallengeDialog(Stage stage, User opponent, MatchManager.GameType game) {
        super(stage, "challenge-dialog.fxml");

        // Set game name
        if (game == MatchManager.GameType.TIC_TAC_TOE) {
            this.gameName.setText("Tic-Tac-Toe");
        } else if (game == MatchManager.GameType.CONNECT4) {
            this.gameName.setText("Connect4");
        } else if (game == MatchManager.GameType.CHESS) {
            this.gameName.setText("Chess");
        }

        this.profileImage.setImage(opponent.getCurrentAvatar().getImage());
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