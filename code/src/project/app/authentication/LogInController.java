package project.app.authentication;

import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainApplication;
import project.app.MainMenuController;
import javafx.scene.input.InputMethodEvent;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.authentication.exceptions.*;
import project.net.Client;

import java.awt.event.ActionEvent;

public class LogInController extends AbstractController {
	@FXML private TextField emailTextField;//Text field where the user will enter their email for login
	@FXML private PasswordField passwordField;//Text field where the user will enter their password for login
	@FXML private Button loginButton;//User will press to initiate a login check (and log them in if their email and password are correct)
	@FXML private Button signupButton;//User will press to be taken to a new screen for account creation
	@FXML private AnchorPane captchaAnchorPane;

	@FXML private ImageView captchaImageView;
	@FXML private CheckBox captchaCheckBox;

	@FXML private TextField captchaTextField;
	@FXML private Label loginStatusText;//Text that should sit somewhere on the GUI. Tells the user if their login information is incorrect
	public LogInController(Stage stage) {
		super(stage, "log-in-view.fxml");
		//TODO once testing is concluded -> Delete the below lines of code
//		String testUsername = ("" + System.currentTimeMillis()).substring(1,13);
//		String testEmail = System.currentTimeMillis() + "billybobby@yahoo.ca";
//		String testPassword = "yahoosecureaccount__";
//		RegisterUser.registerAccount(testUsername, testEmail, testPassword);
//		System.out.println("Test User Information:\nUsername: " + testUsername + "\nEmail: " + testEmail + "\nPassword: " + testPassword);
		//TODO end

		// Create or retrieve test users from Database, you can have less or more
		User testUser1 = Database.readUserFromDBWithEmail("match_user10@gmail.com"); // You can reuse this for your tests
		User testUser2 = Database.readUserFromDBWithEmail("match_user20@gmail.com"); // You can reuse this for your tests

		// If users don't exist, create them
		if (testUser1 == null || testUser2 == null) {
			testUser1 = RegisterUser.registerAccount("match_user_1", "match_user10@gmail.com", "123!password"); // You can reuse this for your tests
			testUser2 = RegisterUser.registerAccount("match_user_2", "match_user20@gmail.com", "!p123assword"); // You can reuse this for your tests
		}

		//Print user information
		System.out.println("Test User1 Information:\nUsername: " + testUser1.getUsername() + "\nEmail: " + testUser1.getEmail() + "\nPassword: 123!password\n");
		System.out.println("Test User2 Information:\nUsername: " + testUser2.getUsername() + "\nEmail: " + testUser2.getEmail() + "\nPassword: !p123assword");
	}
	private User user;//Holds the reference to the user's object (initialized after successful login or registration)

	/**
	 * Runs when the login button is pressed
	 *
	 * @author Jason Duong
	 */
	@FXML
	private void onLogin() {
		String enteredEmail = emailTextField.getText();//Grabs the user's entered email
		String enteredPassword = passwordField.getText();//Grabs the user's entered password

		if (!MainApplication.getConnection()){//If the user is not connected to the server
			//--Changes GUI status text to tell the user that they're not connected to the server--
			loginStatusText.setText("Cannot connect to server. Please reconnect and try again.");
			//TODO by GUI team: modify loginStatusText as needed here (font type, font size, font color, etc)
			//-------------------------------------------------------------------------------------
		} else{
			try{
				user = LogInUser.login(enteredEmail, enteredPassword);//Attempts to log the user in

				//--Sends the user an email to verify their identity before allowing them access to the system--
				//TODO by ath team: Add MFA code here
				//TODO note for ath team -> if user does not input OTP correctly, do "user.logOut()"
				//TODO note for ath team -> if user inputs OTP correctly, then V
				MainMenuController mainMenuController = new MainMenuController(getStage());//Takes the user to the main menu after successfully logging in"
				//TODO note to any applicable team -> MainMenuController mainMenuController = new MainMenuController(getStage(), user);? Should the user object be passed for profile viewing later?
				//TODO note to any applicable team -> where is "Client.setUser(user);"? Method does not exist in Client.java
				mainMenuController.start();//Starts the main menu

				//--GUI formatting--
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
				//------------------
				//----------------------------------------------------------------------------------------------
			} catch (InvalidEmailException e){//User entered an email that is not in the database
				//--Changes GUI status text to tell the user that the entered email is invalid--
				loginStatusText.setText("Invalid email. Please try again.");
				//TODO by GUI team: modify loginStatusText as needed here (font type, font size, font color, etc)
				//------------------------------------------------------------------------------
			} catch (PasswordDoesNotMatchException e){//User entered the incorrect password for the entered email
				//--Changes GUI status text to tell the user that the entered password is invalid--
				int numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Gets the number of log in attempts
				numberOfLoginAttempts = Database.readUserFromDBWithEmail(enteredEmail).getNumberOfLoginAttempts();//Needs to do this a second time in order to obtain the correct value (no idea why)
				if (numberOfLoginAttempts == 5){//The user has made 5 incorrect log in attempts
					loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
				} else{
					loginStatusText.setText("Incorrect password. Remaining log in attempts: " + (5-numberOfLoginAttempts) + ".");
				}
				//TODO by GUI team: modify loginStatusText as needed here (font type, font size, font color, etc)
				//---------------------------------------------------------------------------------
			} catch (AccountLockedException e){//User entered the incorrect password too many times and is now locked
				//--Changes GUI status text to tell the user that their account is locked--
				loginStatusText.setText("Account has been locked. Press Forgot Password to unlock this account.");
				//TODO by GUI team: modify loginStatusText as needed here (font type, font size, font color, etc)
				//-------------------------------------------------------------------------
			}
		}



		/* TODO:
		* check for valid username and password
		* if (invalid) {
		*       also do the logic for locking them out
		*       return;
		* }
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
	private void onSignUp() {
		SignUpController signUpController = new SignUpController(getStage());
		signUpController.start();
	}

	/**
	 * Send the user to another window to reset their password
	 */
	@FXML
	private void onForgotPassword() {
		ResetPasswordController resetPassController = new ResetPasswordController(getStage());
		resetPassController.start();
	}
}
