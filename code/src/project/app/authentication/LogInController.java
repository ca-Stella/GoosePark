package project.app.authentication;

import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.image.ImageView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainMenuController;
import javafx.scene.input.InputMethodEvent;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

import java.awt.event.ActionEvent;

public class LogInController extends AbstractController {
	@FXML private TextField usernameTextField;
	@FXML private PasswordField passwordField;
	@FXML private Button loginButton;
	@FXML private Button signupButton;
	@FXML private AnchorPane captchaAnchorPane;

	@FXML private ImageView captchaImageView;
	@FXML private CheckBox captchaCheckBox;

	@FXML private TextField captchaTextField;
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
		//TODO DELETE WHEN CAPTCHA ENABLED

		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();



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
