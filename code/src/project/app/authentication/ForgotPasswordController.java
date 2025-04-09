package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.EmailVerificationSession;

public class ForgotPasswordController extends AbstractController {
	@FXML private TextField emailTextField;
	@FXML private TextField codeTextField;
	@FXML private VBox codeVBox;
	private EmailVerificationSession session;

	public ForgotPasswordController(Stage stage) {
		super(stage, "send-otp.fxml");
		session = new EmailVerificationSession();
	}

	@FXML
	private void onSendOTP() {
		EmailVerificationSession session = new EmailVerificationSession();
		session.sendEmailOTP(emailTextField.getText());
		codeVBox.setVisible(true);
	}

	@FXML
	private void onVerifyCode() {
		if (session.validateOTP(codeTextField.getText(), emailTextField.getText())) {
			new ResetPasswordDialog(getStage()).showAndWait().ifPresent(password -> {
				System.out.println("Password reset successfully.");
			});
		} else {
			System.out.println("Code not correct please try again.");
		}
	}

	@FXML
	private void onCancel() {
		switchWindow(new LogInController(getStage()));
	}
}
