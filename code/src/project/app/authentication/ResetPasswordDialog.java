package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.AbstractDialog;
import project.data.authentication.Database;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;
import project.data.authentication.exceptions.InvalidPasswordException;
import project.data.authentication.exceptions.PasswordDoesNotMatchException;
import project.net.Client;

public class ResetPasswordDialog extends AbstractDialog<Boolean> {
	@FXML private PasswordField password;
	@FXML private PasswordField confirmPassword;
	@FXML private Label statusLabel;
	private User user;

	public ResetPasswordDialog(Stage stage, String email) {
		super(stage, "reset-password.fxml");
		this.user = Database.readUserFromDBWithEmail(email);
	}

	@FXML
	private void onSave() {
		if (password.getText().equals(confirmPassword.getText())) {
			try {
				UserInformationManager.changePassword(this.user, password.getText());
				closeAndReturn(true);
			} catch (InvalidPasswordException ePass) {
				createErrAlert(ePass, "Please enter a new password.");
				statusLabel.setText("Please enter a new password.");
			} catch (Exception e) {
				createErrAlert(e, "Error");
				//TODO - is there exception for password requirement?
				close();
			}
		} else {
			statusLabel.setText("Passwords do not match. Please try again."); // TODO - is there one for password mismatch in password and confirm password?
		}
	}

	@FXML
	private void onCancel() {
		close();
	}
}
