package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.ConnectDialog;
import project.app.MainMenuController;
import project.app.StatusDecorator;
import project.data.authentication.*;
import project.data.authentication.exceptions.*;
import project.net.Client;

import java.util.Objects;
import java.util.Optional;



public class SignUpController extends AbstractController {
	@FXML
	private TextField usernameTextField;
	@FXML
	private TextField emailTextField;
	@FXML
	private PasswordField passwordField1;
	@FXML
	private PasswordField passwordField2;
	@FXML
	private Button signUpButton;
	@FXML
	private Button logInButton;

	@FXML
	private Label nameDisplay;
	@FXML
	private Label emailLabel;
	@FXML
	private Label usernameLabel;
	@FXML
	private Label passwordLabel;
	@FXML
	private Label confirmPasswordLabel;

	@FXML
	private Label statusRegister;
	@FXML
	private AnchorPane captchaAnchorPane;
	@FXML
	private ImageView captchaView;
	@FXML private ImageView connectionImageView;
	private StatusDecorator usernameDecorator;
	private StatusDecorator password2Decorator;
	private StatusDecorator emailDecorator;
	private StatusDecorator signUpDecorator;
	private StatusDecorator connectionDecorator;

	Image connectedIcon;
	Image disconnectedIcon;



	public SignUpController(Stage stage) {
		super(stage, "sign-up-view.fxml");
	}

	@Override
	protected void connect() {
		usernameDecorator = new StatusDecorator(usernameTextField);
		password2Decorator = new StatusDecorator(passwordField2);
		emailDecorator = new StatusDecorator(emailTextField);
		signUpDecorator = new StatusDecorator(signUpButton);

		connectedIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/link.png")));
		disconnectedIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/broken_link.png")));
		if (Client.isConnectedToServer()) {
			connectionImageView.setImage(connectedIcon);
		}
	}

	private Boolean captchaComplete = false;
	/**
	 * Runs when the sign up is pressed
	 *
	 * @author Nick Holt
	 */
	@FXML
	void onSignUp() {
		// Gathers user inputs from fields
		String username = usernameTextField.getText();
		String email = emailTextField.getText();
		String password = passwordField1.getText();


		if (!Client.isConnectedToServer()) {//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			signUpDecorator.showWarning("Not connected to server. Please connect and try again.");
			//-------------------------------------------------------------------------------------
		} else if (!password.equals(passwordField2.getText())) {
			password2Decorator.showError("Passwords do not match.");
		} else {
			if (!captchaComplete) { // Checks if the CAPTCHA has been complete once for this instance of registration

				//If not, creates a new CAPTCHA dialog and wait
				CaptchaDialog captchaDialog = new CaptchaDialog(getStage());
				captchaDialog.showAndWait().ifPresentOrElse(result -> {
					if (result) {
						captchaComplete = true;
					} else {
						signUpDecorator.showError("Captcha failed. Please try again.");
					}
				}, () -> signUpDecorator.showWarning("Captcha not complete."));
			}
			if (captchaComplete) { // If the CAPTCHA has been complete try to register the user
				try {
					signUpDecorator.showWarning("Loading...");

					User user = RegisterUser.registerAccount(username, email, password); // Try to register user
					// If registration successful, send to Log in screen with success message
					LogInUser.login(username, email);
					switchWindow(new MainMenuController(getStage()));
				} catch (InvalidEmailException e) { // If the email is not formatted correctly
					emailDecorator.showError("Invalid email address.");
				} catch (EmailIsTakenException e) { // If the email is already in the DB
					emailDecorator.showError("Email is already in use.");
				} catch (UsernameIsInDatabaseException e) { // If the username is taken (in DB)
					usernameDecorator.showError("Username is already in use.");
				} catch (InvalidUsernameException | InvalidPasswordException e) {
					signUpDecorator.showError("Invalid username or password.");
				}
			}
		}
	}

	@FXML
	void onBack() {
		LogInController logInController = new LogInController(getStage());
		logInController.start();
	}

	@FXML
	void onSelectServer() {
		ConnectDialog dialog = new ConnectDialog(getStage());
		dialog.showAndWait().ifPresent(connected -> {
			if (connected) {
				connectionImageView.setImage(connectedIcon);
			} else {
				connectionImageView.setImage(disconnectedIcon);
				signUpDecorator.showError("Cannot connect to server. Please try again.");
			}
		});
	}
}

