package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.AbstractDialog;
import project.data.authentication.EmailVerificationSession;

public class EnterOTPDialog extends AbstractDialog<Boolean> {
	@FXML private PasswordField codeTextField;
	@FXML private Label resetStatusLabel;
	private final EmailVerificationSession session;
	private final String email;

	public EnterOTPDialog(Stage stage, String email, EmailVerificationSession session) {
		super(stage, "enter-otp-dialog.fxml");
		this.session = session;
		this.email = email;
	}

	@FXML
	private void onVerifyCode() {
		closeAndReturn(session.validateOTP(codeTextField.getText(), email));
	}

	@FXML
	private void onCancel() {
		close();
	}
}
