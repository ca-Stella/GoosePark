package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.AbstractDialog;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;
import project.data.authentication.exceptions.InvalidPasswordException;
import project.net.Client;

public class ResetPasswordDialog extends AbstractDialog<Boolean> {
	@FXML private PasswordField password;
	@FXML private PasswordField confirmPassword;
	private User user = Client.getUser();

	public ResetPasswordDialog(Stage stage) {
		super(stage, "reset-password.fxml");
	}

	@FXML
	private void onSave() {
		if (password.getText().equals(confirmPassword.getText())) {
			try {
				UserInformationManager.changePassword(user, password.getText());
				closeAndReturn(true);
			} catch (InvalidPasswordException ePass) {
				createErrAlert(ePass, "Please enter a new password.");
			} catch (Exception e) {
				createErrAlert(e, "Error");
				close();
			}
		}
	}

	@FXML
	private void onCancel() {
		close();
	}
}
