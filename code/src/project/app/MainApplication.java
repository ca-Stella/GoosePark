package project.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import project.app.authentication.LogInController;
import project.app.games.chess.ChessController;

import java.io.IOException;

/**
 * MainApplication
 *
 * This class is responsible for launching the application.
 *
 * @author Fred Dilger
 */
public class MainApplication extends Application {
	@Override
	public void start(Stage stage) throws IOException {
		// start at the login screen
		LogInController controller = new LogInController(stage);
		controller.start();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
