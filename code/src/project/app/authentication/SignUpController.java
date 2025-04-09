package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.app.AbstractController;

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

	@FXML
	private void onSignUp() {
		String username = usernameTextField.getText();
		String email = emailTextField.getText();
		String password = passwordField1.getText();

		if (passwordsMustMatchLabel.isVisible()) {
			return;
		}
		/* TODO:
		 * check if the username or email are already taken in the database
		 * create a dialog box or smth telling the user if they are
		 * otherwise create a new user and add it to the database
		 *
		 */

		// send the user back to the login screen
		// we could also send them straight to the main menu but would have to set the client user at this point
		onLogin();
	}

	@FXML
	private void onLogin() {
		LogInController logInController = new LogInController(getStage());
		logInController.start();
	}
}
