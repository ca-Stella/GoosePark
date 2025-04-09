package project.app.profile;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.app.authentication.ForgotPasswordController;
import project.data.authentication.ProfileAvatar;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;
import project.net.Client;

import java.util.Objects;

public class EditProfileController extends AbstractDialog<Boolean> {
	private final User user = Client.getUser();
	private final String initUsername = user.getUsername();
	private final String initEmail = user.getEmail();
	private final ProfileAvatar initAvatar = user.getCurrentAvatar();

	@FXML private TextField usernameField;
	@FXML private TextField emailField;
	@FXML private ToggleButton toggleVisibility;
	@FXML private ImageView visibilityImage;
	@FXML private ImageView avatarImage;
	private ProfileAvatar avatar;

	public EditProfileController(Stage stage) {
		super(stage, "edit-profile.fxml");

	}

	@Override
	protected void connect() {
		onReset();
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
	private void onResetPassword() {
		switchWindow(new ForgotPasswordController(getStage()));
		close();
	}

	@FXML
	private void onSave() {
		boolean fieldsModified = false;
		try {
			if (! user.getEmail().equals(emailField.getText())) {
				fieldsModified = true;
				UserInformationManager.changeEmail(user, emailField.getText());
			}
			if (! user.getUsername().equals(usernameField.getText())) {
				fieldsModified = true;
				UserInformationManager.changeUsername(user, usernameField.getText());
			}
			if (user.getCurrentAvatar() != avatar) {
				fieldsModified = true;
				UserInformationManager.changeAvatar(user, avatar);
			}
		} catch (Exception e) {
			createErrAlert(e, "Failed to modify the user information.");
			onReset();
		}

		closeAndReturn(fieldsModified);
	}

	@FXML
	private void onReset() {
		usernameField.setText(initUsername);
		emailField.setText(initEmail);
		avatarImage.setImage(initAvatar.getImage());

		UserInformationManager.changeUsername(user, initUsername);
		UserInformationManager.changeEmail(user, initEmail);
		UserInformationManager.changeAvatar(user, initAvatar);
	}

	@FXML
	private void onCancel() {
		close();
	}
}

