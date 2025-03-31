package project.app.authentication;

import javafx.fxml.FXML;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.MainMenuController;

public class LogInController extends AbstractController {
	public LogInController(Stage stage) {
		super(stage, "log-in-view.fxml");
	}

	// up to the authentication team to fill out
	@FXML
	private void onLogin() {
		// do login verification
		// if it passes
		MainMenuController mainMenuController = new MainMenuController(getStage());
		mainMenuController.start();
	}
}
