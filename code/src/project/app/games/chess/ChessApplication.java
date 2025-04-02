package project.app.games.chess;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class ChessApplication extends Application {
	@Override
	public void start(Stage stage) throws IOException {
		ChessController controller = new ChessController(stage, null);
		controller.start();
	}

	public static void main(String[] args) {
		launch();
	}
}