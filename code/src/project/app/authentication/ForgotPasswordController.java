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
import project.data.authentication.exceptions.InvalidEmailException;

public class ForgotPasswordController extends AbstractController {
	@FXML private TextField emailTextField;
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
		try {
			session.sendEmailOTP(emailTextField.getText());
		} catch (InvalidEmailException e) {
			resetStatusLabel.setText("Email does not exist in the database. Please try again.");
			resetStatusLabel.setTextFill(Color.RED);
			return;
		}

		//TODO - if successful:
			resetStatusLabel.setText("Email sent!");
			resetStatusLabel.setTextFill(Color.GREEN);
			EnterOTPDialog dialog = new EnterOTPDialog(getStage(), emailTextField.getText(), session);
			dialog.showAndWait().ifPresent(response -> {
				if (response) {
					new ResetPasswordDialog(getStage(), emailTextField.getText()).showAndWait().ifPresent(password -> {
						resetStatusLabel.setText("Password reset successfully.");
						resetStatusLabel.setTextFill(Color.GREEN);
					});
				} else {
					System.out.println("Code not correct please try again.");
				}
			});

	}

	@FXML
	private void onCancel() {
		switchWindow(new LogInController(getStage()));
	}
}
