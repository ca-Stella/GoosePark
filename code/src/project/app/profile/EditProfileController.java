package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.ProfileAvatar;

import java.util.Objects;

public class EditProfileController extends AbstractDialog<Boolean> {
	@FXML TextField usernameField;
	@FXML TextField emailField;
	@FXML TextField passwordShownField;
	@FXML PasswordField passwordHiddenField;
	@FXML ToggleButton toggleVisibility;
	@FXML ImageView visibilityImage;
	@FXML ImageView avatarImage;
	Image openIcon;
	Image closedIcon;
	ProfileAvatar avatar;

	public EditProfileController(Stage stage) {
		super(stage, "edit-profile.fxml");

	}

	@Override
	protected void initialize() {
		try {
			openIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/open_eye.png")));
			closedIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/closed_eye.png")));
		} catch (Exception e) {
			createErrAlert(e, "Failed to load visibility icons.");
		}

		// Bind the text between fields
		passwordShownField.managedProperty().bind(toggleVisibility.selectedProperty());
		passwordShownField.visibleProperty().bind(toggleVisibility.selectedProperty());

		passwordHiddenField.managedProperty().bind(toggleVisibility.selectedProperty().not());
		passwordHiddenField.visibleProperty().bind(toggleVisibility.selectedProperty().not());

		passwordShownField.textProperty().bindBidirectional(passwordHiddenField.textProperty());

		toggleVisibility.setOnAction(e -> {
			if (toggleVisibility.isSelected()) {
				visibilityImage.setImage(closedIcon);
			} else {
				visibilityImage.setImage(openIcon);
			}
		});
	}

	@FXML
	private void onSelectAvatar() {
		SelectAvatarController dialog = new SelectAvatarController(getStage());
		dialog.showAndWait().ifPresent(this::setAvatarImage);
	}

	private void setAvatarImage(ProfileAvatar avatar) {
		this.avatar = avatar;
		avatarImage.setImage(avatar.getImage());
	}

	@FXML
	private void onSave() {
		boolean fieldsModified = false;
		// TODO: validate changes

		closeAndReturn(fieldsModified);
	}

	@FXML
	private void onReset() {
		// TODO: set the field to the initial values
	}

	@FXML
	private void onCancel() {
		close();
	}
}

