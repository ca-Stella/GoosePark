package project.app.matchmaking;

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
import project.data.matchmaking.MatchManager;
import project.net.Client;

public class ChallengeSearchResult extends AbstractController {

    @FXML private ImageView profileImageView;
    @FXML private Label profileName;

    @FXML private HBox resultHBox;

    private User user;
    private MatchManager.GameType gameType;
    private ChallengeController parent;

    public ChallengeSearchResult(Stage stage, User user, MatchManager.GameType gameType, ChallengeController parent) {
        super(stage, "challenge-search-result.fxml");
        this.user = user;
        this.gameType = gameType;
        this.parent = parent;
//        profileImageView.setImage(user.getCurrentAvatar().getImage());
//        profileImageView.setImage(new Image("/../../../../resources/assets/images/avatars/bent_neck_goose.png"));
//        profileImageView.setImage(ProfileAvatar.BENT_NECK_GOOSE.getFilename());


    }

    @Override
    protected void initialize() {
        profileName.setText(user.getUsername());
    }

    @FXML void onClicked(MouseEvent event) {
        System.out.println(user.getUsername());
        parent.setSelected(user);
        if (resultHBox.getStyleClass().contains("selected-challenge-result")) {
            resultHBox.getStyleClass().removeAll("selected-challenge-result");
        } else {
            resultHBox.getStyleClass().add("selected-challenge-result");
        }

    }

    public User getUser() {
        return user;
    }

}
