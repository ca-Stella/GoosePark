package project.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * AbstractController
 *
 * This class allows a controller to be constructed with a non-zero number of parameters, and can connect into other
 * controllers while loading its own FXML file.
 *
 * @author Fred Dilger
 */
public abstract class AbstractController {
	private Stage stage = null;
	private final String RESOURCE_PATH;

	/**
	 * @param fxmlPath The file name of the FXML resource file that will be loaded and connected to this controller.
	 */
	public AbstractController(String fxmlPath) {
		RESOURCE_PATH = fxmlPath;
	}

	/**
	 * Loads the resource files from FXML_PATH then sets the controller for the window to this controller.
	 * It then shows the completed scene.
	 */
	public void start(Stage stage) {
		this.stage = stage;
		Scene scene = new Scene((Parent) load());

		if (scene != null) {
			stage.setScene(scene);
			stage.show();
		}
	}

	/**
	 * Loads the resource file from FXML_PATH and sets the controller to this controller.
	 *
	 * @return A node with controller attached.
	 */
	public Node load() {
		Node node;
		FXMLLoader fxmlLoader = new FXMLLoader(getResource());

		try {
			fxmlLoader.setController(this);
			node = fxmlLoader.load();
			connect();
		} catch (IOException e) {
			createErrAlert(e, "Failed to load scene");
			return null;
		}

		return node;
	}

	/**
	 * If the child class needs to connect components this method should be overridden
	 * Connects extra components after the parent controller has been loaded.
	 * @throws IOException if there is an issue loading an FXML file or connecting components.
	 */
	protected void connect() throws IOException {}

	/**
	 * Creates an alert dialog when an error occurs so that the user knows when something has gone wrong.
	 * @param err The error that is the cause of this alert.
	 * @param headerText The text explaining the scenario of the alert.
	 */
	public void createErrAlert(Exception err, String headerText) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle("Failure");
		alert.setHeaderText(headerText);
		alert.setContentText("The following error was thrown:\n" + err.getMessage());
		alert.showAndWait();
	}


	/**
	 * @return The resource path for the FXML file of this controller.
	 */
	public URL getResource() {
		return this.getClass().getResource(RESOURCE_PATH);
	}

	public Stage getStage() {
		return stage;
	}
}
