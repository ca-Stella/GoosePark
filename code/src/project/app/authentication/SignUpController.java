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


	public PasswordField getPasswordField1() {
		return passwordField1;
	}

	public SignUpController(Stage stage) {
		super(stage, "sign-up-view.fxml");
	}

	@Override
	protected void connect() {
		passwordField1.setOnAction(event ->
				statusRegister.setVisible(!passwordField1.getText().equals(passwordField2.getText())));
	}

	private User user;

	private Boolean captchaComplete = false;
	/**
	 * Runs when the sign up is pressed
	 *
	 * @author Nick Holt
	 */
	@FXML
	private void onSignUp() {
		// Gathers user inputs from fields
		String username = usernameTextField.getText();
		String email = emailTextField.getText();
		String password = passwordField1.getText();


		if (!MainApplication.getConnection()) {//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			statusRegister.setText("Cannot connect to server. Please reconnect and try again.");
			//TODO by GUI team: modify loginRegister as needed here (font type, font size, font color, etc)

			//-------------------------------------------------------------------------------------
		} else if(password.equals(passwordField2.getText())) {
			if (!captchaComplete) { // Checks if the CAPTCHA has been complete once for this instance of registration

				//If not, creates a new CAPTCHA dialog and wait
				CaptchaDialog captchaDialog = new CaptchaDialog(getStage());
				Optional<Boolean> passed = captchaDialog.showAndWait(); // waits for dialog return
				if (passed.isPresent()) { // Checks if the optional boolean is present
					if (passed.get()) { // Checks if passed is true (the CAPTCHA was successfully guessed
						captchaComplete = true; // Set captchaComplete boolean to true
					} else {
						// If CAPTCHA is incorrectly guessed 3 times, account registration is aborted and user sent to
						// sign in menu. A status message is displayed at sign in menu with the failure.
						loginWithStatus("Captcha failed. Account registration aborted.");
					}
				}
			}
			if (captchaComplete) { // If the CAPTCHA has been complete try to register the user
				try {
					statusRegister.setText("Loading..."); // Set text to loading (in case of slow database calls)
					statusRegister.setVisible(true);

					user = RegisterUser.registerAccount(username, email, password); // Try to register user
					// If registration successful, send to Log in screen with success message
					loginWithStatus("Account successfully created.");

				} catch (InvalidEmailException e) { // If the email is not formatted correctly
					statusRegister.setText("Email not recognized. Please try again."); // display proper error
					statusRegister.setVisible(true);
				} catch (EmailIsTakenException e) { // If the email is already in the DB
					// display error message to user
					statusRegister.setText("This email is already associated with an account. Try logging in.");
					statusRegister.setVisible(true);
				} catch (UsernameIsInDatabaseException e) { // If the username is taken (in DB)
					// display error message to user
					statusRegister.setText("This username is taken.");
					statusRegister.setVisible(true);
				} catch (InvalidUsernameException | InvalidPasswordException e) {
					// Check if the username is invalid or password is invalid, and display the error, along with a
					// specific message
					statusRegister.setText(e.getMessage());
					statusRegister.setVisible(true);
				}
			}
		}else{
			statusRegister.setText("Passwords do not match!");
			statusRegister.setVisible(true);
		}




			//TODO Is this needed? v
			if (statusRegister.isVisible()) {
				return;
			}


			// send the user back to the login screen
			// we could also send them straight to the main menu but would have to set the client user at this point


	}




	@FXML
	private void onBack(){
		LogInController logInController = new LogInController(getStage());
		logInController.start();
	}
	/**
	 * Allows a logIn window to be displayed with a status message after registration
	 *
	 * @author Nick Holt
	 */
	private void loginWithStatus(String statusMessage) {
		LogInController logInController = new LogInController(getStage()); // Creates a new logInController instance
		logInController.registerStatus(statusMessage); // Sets the registrationStatus to appropriate status text
		logInController.start(); // Start controller
	}
}

