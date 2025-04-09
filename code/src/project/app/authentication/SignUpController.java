package project.app.authentication;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import project.app.AbstractController;
import project.app.MainApplication;
import project.data.authentication.*;
import project.data.authentication.exceptions.*;
import javafx.embed.swing.SwingFXUtils;

import java.util.Optional;

public class SignUpController extends AbstractController {
	@FXML private TextField usernameTextField;
	@FXML private TextField emailTextField;
	@FXML private PasswordField passwordField1;
	@FXML private PasswordField passwordField2;
	@FXML private Button signUpButton;
	@FXML private Button logInButton;
	@FXML private Label passwordsMustMatchLabel;

	@FXML private Label nameDisplay;
	@FXML private Label emailLabel;
	@FXML private Label usernameLabel;
	@FXML private Label passwordLabel;
	@FXML private Label confirmPasswordLabel;

	@FXML private Label statusRegister;
	@FXML private AnchorPane captchaAnchorPane;
	@FXML private ImageView captchaView;

	public PasswordField getPasswordField1() {
		return passwordField1;
	}

	public SignUpController(Stage stage) {
		super(stage, "sign-up-view.fxml");
	}

	@Override
	protected void initialize() {
		passwordField1.setOnAction(event ->
			passwordsMustMatchLabel.setVisible(!passwordField1.getText().equals(passwordField2.getText())));
	}
	private User user;
	@FXML
	private void onSignUp() {
		String username = usernameTextField.getText();
		String email = emailTextField.getText();
		String password = passwordField1.getText();


		if (!MainApplication.getConnection()){//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			statusRegister.setText("Cannot connect to server. Please reconnect and try again.");
			//TODO by GUI team: modify loginRegister as needed here (font type, font size, font color, etc)

			//-------------------------------------------------------------------------------------
		} else {
			try {
				user = RegisterUser.registerAccount(username, email, password);
				captchaAnchorPane.setVisible(true);
				FadeTransition fadeIn = new FadeTransition(
						Duration.millis(100)
				);
				fadeIn.setNode(captchaAnchorPane);

				fadeIn.setFromValue(0.0);
				fadeIn.setToValue(1.0);
				fadeIn.setCycleCount(1);
				fadeIn.setAutoReverse(false);
				fadeIn.play();

				CaptchaDialog captchaDialog = new CaptchaDialog(getStage());
				Optional<Boolean> passed = captchaDialog.showAndWait();



			} catch (InvalidEmailException e) {
				statusRegister.setText("Invalid email. Please try again.");
			} catch (EmailIsTakenException e) {
				statusRegister.setText("This email is already associated with an account. Try logging in.");
			} catch (UsernameIsInDatabaseException e) {
				statusRegister.setText("This username is taken.");
			} catch (InvalidUsernameException | InvalidPasswordException e) {
				statusRegister.setText(e.getMessage());
			}

			if (passwordsMustMatchLabel.isVisible()) {
				return;
			}
		}


		// send the user back to the login screen
		// we could also send them straight to the main menu but would have to set the client user at this point
		//onLogin();
	}

	@FXML
	private void onLogin() {
		LogInController logInController = new LogInController(getStage());
		logInController.start();
	}
}
