package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.ProfileAvatar;
import project.net.Client;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SelectAvatarController extends AbstractDialog<ProfileAvatar> {
	@FXML private FlowPane avatarFlowPane;
	private final ToggleGroup group = new ToggleGroup();
	private ProfileAvatar selectedAvatar;

	public SelectAvatarController(Stage stage) {
		super(stage, "select-avatar-dialog.fxml");
	}

	@Override
	protected void initialize() {
		for (ProfileAvatar avatar : ProfileAvatar.values()) {
			ToggleButton toggleButton = new ToggleButton();
			toggleButton.setPrefSize(100, 100);
			toggleButton.setMinSize(100, 100);

			ImageView imageView = new ImageView(avatar.getImage());
			imageView.setFitWidth(100);  // Set size if needed
			imageView.setFitHeight(100);
			imageView.setPreserveRatio(true);
			toggleButton.setGraphic(imageView);
			toggleButton.setOnAction(e -> selectedAvatar = avatar);

			// Add the ToggleButton to the ToggleGroup
			toggleButton.setToggleGroup(group);

			// Add the ToggleButton to the avatarFlowPane
			avatarFlowPane.getChildren().add(toggleButton);
		}
	}


	@FXML
	private void onSave() {
		if (Client.getUser().getCurrentAvatar() == selectedAvatar) {
			close();
		} else {
			closeAndReturn(selectedAvatar);
		}
	}

	@FXML
	private void onCancel() {
		close();
	}
}
