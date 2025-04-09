package project.app.authentication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.data.authentication.*;
import project.data.authentication.exceptions.*;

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

		try{
			user = RegisterUser.registerAccount(username, email, password);
        }catch (InvalidUsernameException | InvalidPasswordException e){
			statusRegister.setText(e.getMessage());
		}catch (InvalidEmailException e){
			statusRegister.setText("Invalid email. Please try again.");
		} catch (EmailIsTakenException e){
			statusRegister.setText("This email is already associated with an account. Try logging in.");
		}catch (UsernameIsInDatabaseException e){
			statusRegister.setText("This username is taken.");
		}

		if (passwordsMustMatchLabel.isVisible()) {
			return;
		}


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
