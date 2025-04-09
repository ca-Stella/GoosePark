package project.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Dialog;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import project.app.authentication.LogInController;
import project.app.games.chess.ChessController;
import project.data.authentication.RegisterUser;
import project.data.authentication.UserInformationManager;
import project.net.Client;
import project.net.Server;

import java.io.IOException;

/**
 * MainApplication
 *
 * This class is responsible for launching the application.
 *
 * @author Fred Dilger
 */
public class MainApplication extends Application {

	static private boolean isConnectedToServer;//Used to check if the client is connected to the server

	@Override
	public void start(Stage stage) throws IOException {
		// start at the login screen
		LogInController controller = new LogInController(stage);
		controller.start();

		stage.setOnCloseRequest((WindowEvent event) -> {
			try {
				Client.disconnect();
				Client.getUser().logOut();
			} catch (NullPointerException e) {
				System.out.println("Client was not connected to server.");
			}
			System.exit(0);
		});
	}

	public static void main(String[] args) {
		isConnectedToServer = Client.connectToServer("127.0.0.1", Server.getServerPort());
		launch(args);
	}

	static public boolean getConnection(){
		return isConnectedToServer;
	}

}
