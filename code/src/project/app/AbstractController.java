package project.app;

import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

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

	}

	/**
	 * If the child class needs to connect components this method should be overridden
	 * Connects extra components after the parent controller has been loaded.
	 * @throws IOException if there is an issue loading an FXML file or connecting components.
	 */
	protected void connect() throws IOException {}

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
