package project.app.matchmaking;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.Database;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import javafx.scene.image.ImageView;

import java.io.IOException;
import java.net.URL;

public class AcceptChallengeDialog extends AbstractDialog<Boolean> {
    private URL resource;
    @FXML private ImageView profileImage;
    @FXML private Label challengerName;
    @FXML private Label gameName;
    private final MatchManager.GameType game;
    private final User opponent;
    private final String opponentId;


    public AcceptChallengeDialog(Stage stage, String opponentID, MatchManager.GameType game) {
        super(stage, "challenge-dialog.fxml");
        this.game = game;
        this.opponentId = opponentID;
        this.opponent = opponentID == null ? null : Database.readUserFromDBWithUID(opponentID);
    }

    @Override
    protected void connect() throws IOException {
        // Set game name
        if (game == MatchManager.GameType.TIC_TAC_TOE) {
            this.gameName.setText("Tic-Tac-Toe");
        } else if (game == MatchManager.GameType.CONNECT4) {
            this.gameName.setText("Connect4");
        } else if (game == MatchManager.GameType.CHESS) {
            this.gameName.setText("Chess");
        }

        if (opponent == null) {
            return;
        }
        this.profileImage.setImage(opponent.getCurrentAvatar().getImage());
        this.challengerName.setText(opponent.getUsername());
    }

    @FXML
    void onAccept() {
        closeAndReturn(Boolean.TRUE);
    }

    @FXML
    void onDeny() {
        closeAndReturn(Boolean.FALSE);
    }

    public String getOpponentID() {
        return opponentId;
    }
}