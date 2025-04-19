package project.app.authentication;

import javafx.animation.Interpolator;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.ConnectDialog;
import project.app.MainApplication;
import project.app.MainMenuController;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
import project.data.authentication.*;
import project.data.authentication.exceptions.*;
import javafx.animation.RotateTransition;
import project.net.Client;

import java.util.Objects;

public class LogInController extends AbstractController {
	@FXML private TextField emailTextField;//Text field where the user will enter their email for login
	@FXML private PasswordField passwordField;//Text field where the user will enter their password for login
	@FXML private Button loginButton;//User will press to initiate a login check (and log them in if their email and password are correct)
	@FXML private Button signupButton;//User will press to be taken to a new screen for account creation
	@FXML private AnchorPane captchaAnchorPane;

	@FXML private ImageView captchaImageView;
	@FXML private ImageView connectionImageView;
	@FXML private CheckBox captchaCheckBox;
	@FXML private Button logoButton;

	@FXML private TextField captchaTextField;
	private String pendingStatus;
	Image connectedIcon;
	Image disconnectedIcon;

	@FXML private Label loginStatusText;//Text that should sit somewhere on the GUI. Tells the user if their login information is incorrect

	public LogInController(Stage stage) {
		super(stage, "log-in-view.fxml");
	}

	@Override
	protected void connect() {
		// Transition from: https://docs.oracle.com/javafx/2/api/javafx/animation/RotateTransition.html
		RotateTransition rt = new RotateTransition(Duration.millis(4000), logoButton);
		rt.setByAngle(360);
		rt.setCycleCount(RotateTransition.INDEFINITE);
		rt.setInterpolator(Interpolator.LINEAR);
		rt.play();

		if (pendingStatus != null && !pendingStatus.isBlank()) { // If there is a pending status
			loginStatusText.setText(pendingStatus); // Set the loginStatusText to the pending status
			loginStatusText.setVisible(true);
			pendingStatus = null; // clear it after use
		} else {
			loginStatusText.setText(" "); // set to empty if no pending status
		}

		connectedIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/link.png")));
		disconnectedIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/broken_link.png")));
		if (Client.isConnectedToServer()) {
			connectionImageView.setImage(connectedIcon);
		}
	}

	/**
	 * Runs when the login button is pressed
	 *
	 * @author Jason Duong
	 */
	@FXML
	void onLogin() {
		String enteredEmail = emailTextField.getText();//Grabs the user's entered email
		String enteredPassword = passwordField.getText();//Grabs the user's entered password

		if (!Client.isConnectedToServer()) {//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			onSelectServer();
			return;
		}

		try {
			User user = LogInUser.login(enteredEmail, enteredPassword);//Attempts to log the user in
			EmailVerificationSession session = new EmailVerificationSession();//Creates a new email verification session
			//--Sends the user an email to verify their identity before allowing them access to the system--
			session.sendEmailOTP(emailTextField.getText());

			EnterOTPDialog dialog = new EnterOTPDialog(getStage(), emailTextField.getText(), session);
			dialog.showAndWait().ifPresent(response -> {
				if (response) {
					MainMenuController mainMenuController = new MainMenuController(getStage());//Takes the user to the main menu after successfully logging in"
					mainMenuController.start();//Starts the main menu

				} else {
					System.out.println("Code not correct please try again.");
				}
			});

			//----------------------------------------------------------------------------------------------
		} catch (InvalidEmailException e) {//User entered an email that is not in the database
			//--Changes GUI status text to tell the user that the entered email is invalid--
			loginStatusText.setText("Invalid email. Please try again.");
			//------------------------------------------------------------------------------
		} catch (PasswordDoesNotMatchException e) {//User entered the incorrect password for the entered email
			//--Changes GUI status text to tell the user that the entered password is invalid--
			int numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Gets the number of log in attempts
			numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Needs to do this a second time in order to obtain the correct value (no idea why)
			if (numberOfLoginAttempts == 5) {//The user has made 5 incorrect log in attempts
				loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
			} else {
				loginStatusText.setText("Incorrect password. Remaining log in attempts: " + (5 - numberOfLoginAttempts) + ".");
			}
			//---------------------------------------------------------------------------------
		} catch (AccountLockedException e) {//User entered the incorrect password too many times and is now locked
			//--Changes GUI status text to tell the user that their account is locked--
			loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
			//-------------------------------------------------------------------------
		}
	}


	/**
	 * Send the user to another window to create an account
	 */
	@FXML
	void onSignUp() {
		switchWindow(new SignUpController(getStage()));
	}
	/**
	 * processes status message from registration
	 * @author Nick Holt
	 */
	public void registerStatus(String msg) {
		if (loginStatusText != null) { // if the loginStatusText is loaded
			loginStatusText.setText(msg); // set the text to the appropriate message
			loginStatusText.setVisible(true);
		} else { // if the loginStatusText is not loaded
			pendingStatus = msg; // save the message as a variable
		}
	}


	/**
	 * Send the user to another window to reset their password
	 */
	@FXML
	void onForgotPassword() {
		switchWindow(new ForgotPasswordController(getStage()));
	}

	@FXML
	void onSelectServer() {
		ConnectDialog dialog = new ConnectDialog(getStage());
		dialog.showAndWait().ifPresent(connected -> {
			if (connected) {
				connectionImageView.setImage(connectedIcon);
				loginStatusText.setText("");
			} else {
				connectionImageView.setImage(disconnectedIcon);
				loginStatusText.setText("Cannot connect to server.\nPlease verify port number and IP address and try again.");
			}
		});
	}
}
