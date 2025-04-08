package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.app.AbstractController;

public class ForgotPasswordController extends AbstractController {
	@FXML private TextField email;
	@FXML private TextField code;
	@FXML private VBox codeVBox;
	public ForgotPasswordController(Stage stage) {
		super(stage, "send-otp.fxml");
	}

	@FXML
	private void onSendOTP() {

	}

	@FXML
	private void onVerifyCode() {
		// TODO check the if the code is correct
		if (true) {
			new ResetPasswordDialog(getStage()).showAndWait().ifPresent(password -> {
				System.out.println("Password reset successfully.");
			});
		} else {
			System.out.println("Code not correct please try again.");
		}
	}
}
