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
		FXMLLoader fxmlLoader = new FXMLLoader(ChessApplication.class.getResource("chess-view.fxml"));
		ChessController controller = new ChessController(stage, null, null);
//		FXMLLoader fxmlLoader = new FXMLLoader(controller.getGameResource());
		fxmlLoader.setController(controller);
		Scene scene = new Scene(fxmlLoader.load(), 400, 400);
		stage.setTitle("Chess Game");
		stage.setScene(scene);
		stage.show();
	}

	public static void main(String[] args) {
		launch();
	}
}