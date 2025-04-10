package project.app.authentication;

import project.app.AbstractDialog;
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
import java.util.concurrent.TimeUnit;

/**
 * Dialog for CAPTCHA instance
 *
 * @author Nick Holt
 */
public class CaptchaDialog extends AbstractDialog<Boolean> {
    @FXML private ImageView captchaImageView;
    @FXML private TextField captchaInput;
    @FXML private Label errorLabel;
    @FXML private Button enter;


    private Captcha2 captcha;

    public CaptchaDialog(Stage stage) {
        super(stage, "captcha-dialog.fxml");
    }

    /**
     * Initializes the dialog with CAPTCHA image and blank errorLabel
     *
     * @author Nick Holt
     */
    @FXML
    protected void initialize() {
        captcha = new Captcha2();
        Image fxImage = SwingFXUtils.toFXImage(captcha.captcha, null);
        captchaImageView.setImage(fxImage);
        errorLabel.setVisible(false);
    }

    /**
     * When user presses submit on a CAPTCHA guess
     *
     * @author Nick Holt
     */
    @FXML
    private void onAttempt() {
        String userInput = captchaInput.getText(); // gets text from input field
        try {
            boolean result = captcha.verifyInput(userInput); // verify the user input
            if (result) { // if the result is true (correct)
                closeAndReturn(true); // return to register screen with true value
            } else { // If the result is false (incorrect)
                errorLabel.setText("Incorrect CAPTCHA. Try again."); // Set errorLabel to inform user
                errorLabel.setVisible(true);
            }
        } catch (CaptchaIncorrectException e) { // If CaptchaIncorrectException thrown (user guesses CAPTCHA wrong 3 times)
            errorLabel.setVisible(true); //
            closeAndReturn(false); // return to register screen with a false value
        }
    }

    /**
     * When user presses reset on a CAPTCHA window
     *
     * @author Nick Holt
     */
    @FXML
    private void reset(){
        captcha.regenerateCaptcha(); // regenerates CAPTCHA image and code
        Image fxImage = SwingFXUtils.toFXImage(captcha.captcha, null); // display new CAPTCHA
        captchaImageView.setImage(fxImage);
        errorLabel.setVisible(false); // remove error
    }

}
