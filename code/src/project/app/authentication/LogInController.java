package project.app.authentication;

import javafx.animation.Interpolator;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainApplication;
import project.app.MainMenuController;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
import project.data.authentication.*;
import project.data.authentication.exceptions.*;
import javafx.animation.RotateTransition;

public class LogInController extends AbstractController {
	@FXML private TextField emailTextField;//Text field where the user will enter their email for login
	@FXML private PasswordField passwordField;//Text field where the user will enter their password for login
	@FXML private Button loginButton;//User will press to initiate a login check (and log them in if their email and password are correct)
	@FXML private Button signupButton;//User will press to be taken to a new screen for account creation
	@FXML private AnchorPane captchaAnchorPane;

	@FXML private ImageView captchaImageView;
	@FXML private CheckBox captchaCheckBox;
	@FXML private Button logoButton;

	@FXML private TextField captchaTextField;
	private String pendingStatus;
	private User user;//Holds the reference to the user's object (initialized after successful login or registration)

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
		}else{
			loginStatusText.setText(" "); // set to empty if no pending status
		}



		//TODO ALL TEST CODE
		//TODO once testing is concluded -> Delete the below lines of code
//		String testUsername = ("" + System.currentTimeMillis()).substring(1,13);
//		String testEmail = System.currentTimeMillis() + "billybobby@yahoo.ca";
//		String testPassword = "yahoosecureaccount__";
//		RegisterUser.registerAccount(testUsername, testEmail, testPassword);
//		System.out.println("Test User Information:\nUsername: " + testUsername + "\nEmail: " + testEmail + "\nPassword: " + testPassword);
		//TODO end

		// Create or retrieve test users from Database, you can have less or more
//		User testUser1 = Database.readUserFromDBWithEmail("match_user10@gmail.com"); // You can reuse this for your tests
//		User testUser2 = Database.readUserFromDBWithEmail("match_user20@gmail.com"); // You can reuse this for your tests
//
//		// If users don't exist, create them
//		if (testUser1 == null || testUser2 == null) {
//			testUser1 = RegisterUser.registerAccount("match_user_1", "match_user10@gmail.com", "123!password"); // You can reuse this for your tests
//			testUser2 = RegisterUser.registerAccount("match_user_2", "match_user20@gmail.com", "!p123assword"); // You can reuse this for your tests
//		}
//
//		//Print user information
//		System.out.println("Test User1 Information:\nUsername: " + testUser1.getUsername() + "\nEmail: " + testUser1.getEmail() + "\nPassword: 123!password\n");
//		System.out.println("Test User2 Information:\nUsername: " + testUser2.getUsername() + "\nEmail: " + testUser2.getEmail() + "\nPassword: !p123assword");

		//TODO ALL TEST CODE END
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
		//EmailVerificationSession session = new EmailVerificationSession();//Creates a new email verification session
		//Client.sendEmail(enteredEmail, "Your OTP", "Your OTP is: " + session.getOTP());

		if (!MainApplication.getConnection()) {//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			loginStatusText.setText("Cannot connect to server. Please reconnect and try again.");

		} else {
			try {
				user = LogInUser.login(enteredEmail, enteredPassword);//Attempts to log the user in
				EmailVerificationSession session = new EmailVerificationSession();//Creates a new email verification session
				//--Sends the user an email to verify their identity before allowing them access to the system--
				//TODO by ath team: Add MFA code here
				try {
					session.sendEmailOTP(emailTextField.getText());
				} catch (InvalidEmailException e) {
					//resetStatusLabel.setText("Email does not exist in the database. Please try again.");
					//resetStatusLabel.setTextFill(Color.RED);
					return;
				}

				EnterOTPDialog dialog = new EnterOTPDialog(getStage(), emailTextField.getText(), session);
				dialog.showAndWait().ifPresent(response -> {
					if (response) {
						MainMenuController mainMenuController = new MainMenuController(getStage());//Takes the user to the main menu after successfully logging in"
						mainMenuController.start();//Starts the main menu

					} else {
						System.out.println("Code not correct please try again.");
					}
				});

				//TODO note for ath team -> if user does not input OTP correctly, do "user.logOut()"
				//TODO note for ath team -> if user inputs OTP correctly, then V
				//TODO note to any applicable team -> MainMenuController mainMenuController = new MainMenuController(getStage(), user);? Should the user object be passed for profile viewing later?
				//TODO note to any applicable team -> where is "Client.setUser(user);"? Method does not exist in Client.java


				//TODO exception for "email is null or empty" is not caught - set the label to show the message + test it out

				//----------------------------------------------------------------------------------------------
			} catch (InvalidEmailException e) {//User entered an email that is not in the database
				//--Changes GUI status text to tell the user that the entered email is invalid--
				loginStatusText.setText("Invalid email. Please try again.");
				//------------------------------------------------------------------------------
			} catch (
				PasswordDoesNotMatchException e) {//User entered the incorrect password for the entered email
				//--Changes GUI status text to tell the user that the entered password is invalid--
				int numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Gets the number of log in attempts
				numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Needs to do this a second time in order to obtain the correct value (no idea why)
				if (numberOfLoginAttempts == 5) {//The user has made 5 incorrect log in attempts
					loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
				} else {
					loginStatusText.setText("Incorrect password. Remaining log in attempts: " + (5 - numberOfLoginAttempts) + ".");
				}
				//---------------------------------------------------------------------------------
			} catch (
				AccountLockedException e) {//User entered the incorrect password too many times and is now locked
				//--Changes GUI status text to tell the user that their account is locked--
				loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
				//-------------------------------------------------------------------------
			}
		}



		/* TODO:
		 *
		 * do the captcha here? idk where the captcha is supposed to go guys
		 *
		 * once everything is validated get the user information from the database and set the client's
		 * user to the new user
		 * Client.setUser(user)
		 */
		//TODO DELETE WHEN CAPTCHA ENABLED

		//MainMenuController mainMenuController = new MainMenuController(getStage());
		//mainMenuController.start();


		//TODO ENABLE CAPTCHA LATER
		//TODO ADD onKeyTyped="#onCaptchaChange" TO CAPTCHATEXTFIELD
/*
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
		*/
	}

	/*
	//TODO ENABLE CAPTCHA LATER
	@FXML
	void onCaptchaChange(KeyEvent event) {

		if (captchaTextField.getText().equals("captcha")) {
			captchaCheckBox.setSelected(true);
			PauseTransition pause = new PauseTransition(Duration.millis(500));



			FadeTransition fadeCheck = new FadeTransition(
					Duration.millis(500)
			);
			fadeCheck.setNode(captchaCheckBox);

			fadeCheck.setFromValue(0.0);
			fadeCheck.setToValue(1.0);
			fadeCheck.setCycleCount(1);
			fadeCheck.setAutoReverse(false);
			fadeCheck.setOnFinished(e -> {
				pause.play();

			});
			pause.setOnFinished(e -> {

				MainMenuController mainMenuController = new MainMenuController(getStage());
				mainMenuController.start();
			});


			fadeCheck.play();


		}
	}


	 */


	/**
	 * Send the user to another window to create an account
	 */
	@FXML
	void onSignUp() {
		SignUpController signUpController = new SignUpController(getStage());
		signUpController.start();
	}
	/**
	 * processes status message from registration
	 * @Author Nick Holt
	 */
	public void registerStatus(String msg) {
		if (loginStatusText != null) { // if the loginStatusText is loaded
			loginStatusText.setText(msg); // set the text to the appropriate message
			loginStatusText.setVisible(true);
		}else{ // if the loginStatusText is not loaded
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
}
