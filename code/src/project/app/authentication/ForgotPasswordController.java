package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.EmailVerificationSession;

public class ForgotPasswordController extends AbstractController {
	@FXML private TextField emailTextField;
	@FXML private PasswordField codeTextField;
	@FXML private VBox codeVBox;
	@FXML private VBox enterEmailVBox;
	@FXML private Label resetStatusLabel;
	private EmailVerificationSession session;

	public ForgotPasswordController(Stage stage) {
		super(stage, "send-otp.fxml");
		session = new EmailVerificationSession();

	}

	@Override
	protected void connect() {
		resetStatusLabel.setText(" ");
	}

	@FXML
	private void onSendOTP() {
		EmailVerificationSession session = new EmailVerificationSession();
		session.sendEmailOTP(emailTextField.getText());
		//TODO - THROW EXCEPTIONS BASED ON EMAIL ENTERED?
			resetStatusLabel.setText("Email does not exist in the database. Please try again.");
			resetStatusLabel.setTextFill(Color.RED);


		//TODO - if successful:
			codeVBox.setVisible(true);
			resetStatusLabel.setText("Email sent!");
			resetStatusLabel.setTextFill(Color.GREEN);
	}

	@FXML
	private void onVerifyCode() {
		if (session.validateOTP(codeTextField.getText(), emailTextField.getText())) {
			new ResetPasswordDialog(getStage()).showAndWait().ifPresent(password -> {
				resetStatusLabel.setText("Password reset successfully.");
				resetStatusLabel.setTextFill(Color.GREEN);
			});
		} else {
			System.out.println("Code is not correct. Please try again.");
		}
	}

	@FXML
	private void onCancel() {
		switchWindow(new LogInController(getStage()));
	}
}
