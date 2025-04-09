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
public class CaptchaDialog extends AbstractDialog<Boolean> {
    @FXML private ImageView captchaImageView;
    @FXML private TextField captchaInput;
    @FXML private Label errorLabel;
    @FXML private Button enter;

    private Captcha2 captcha;

    public CaptchaDialog(Stage parentStage) {
        super(parentStage, "captcha-dialog.fxml");
    }

    @Override
    protected void initialize() {
        captcha = new Captcha2();
        Image fxImage = SwingFXUtils.toFXImage(captcha.captcha, null);
        captchaImageView.setImage(fxImage);
        errorLabel.setVisible(false);
    }

    @FXML
    private void onAttempt() {
        String userInput = captchaInput.getText();
        try {
            boolean result = captcha.verifyInput(userInput);
            if (result) {
                closeAndReturn(true);
            } else {
                errorLabel.setText("Incorrect CAPTCHA. Try again.");
                errorLabel.setVisible(true);
            }
        } catch (Exception e) {
            errorLabel.setText(e.getMessage());
            errorLabel.setVisible(true);
            LogInController logInController = new LogInController(getStage());
            logInController.start();
        }
    }

}
