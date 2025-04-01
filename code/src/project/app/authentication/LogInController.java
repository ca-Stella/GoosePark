package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainMenuController;

public class LogInController extends AbstractController {
	@FXML private TextField usernameTextField;
	@FXML private PasswordField passwordField;
	@FXML private Button loginButton;
	@FXML private Button signupButton;

	public LogInController(Stage stage) {
		super(stage, "log-in-view.fxml");
	}

	// up to the authentication team to fill out
	@FXML
	private void onLogin() {
		String username = usernameTextField.getText();
		String password = passwordField.getText();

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

		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}

	@FXML
	private void onSignUp() {
		SignUpController signUpController = new SignUpController(getStage());
		signUpController.start();
	}
	@FXML
	private void onForgotPassword() {
		//TODO
	}
}
