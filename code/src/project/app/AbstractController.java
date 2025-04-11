package project.app;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.scene.text.Font;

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
	private URL resource;

	/**
	 * @param stage The stage that the scene will be added to
	 * @param fxmlPath The file name of the FXML resource file that will be loaded and connected to this controller.
	 */
	public AbstractController(Stage stage, String fxmlPath) {
		this(stage, fxmlPath, null);
		Font.loadFont(getClass().getResourceAsStream("/assets/fonts/DoctorSoosBold.ttf"), 16);
	}

	/**
	 * @param stage The stage that the scene will be added to
	 * @param fxmlPath The path for the FXML resource file that will be loaded and connected to this controller
	 * @param controllerClass The specific class of the controller if different then "this.getClass()"
	 */
	public AbstractController(Stage stage, String fxmlPath, Class<? extends AbstractController> controllerClass) {
		setResource(fxmlPath, controllerClass);
		Font.loadFont(getClass().getResourceAsStream("/assets/fonts/DoctorSoosBold.ttf"), 16);
		this.stage = stage;
	}

	/**
	 * Loads the resource files from FXML_PATH then sets the controller for the window to this controller.
	 * It then shows the completed scene.
	 */
	public void start() {
		Scene node;

		try {
			node = (Scene) load();
		} catch (ClassCastException e) {
			node = new Scene((Parent) load());
		}

		if (node != null) {
			node.getStylesheets().add("global-style.css");
//			Font.loadFont(getClass().getResourceAsStream("/assets/fonts/DoctorSoosBold.ttf"), 16);
			node.setUserData(this);
			stage.setScene(node);
			stage.show();
		}
	}

	/**
	 * Loads the resource file from FXML_PATH and sets the controller to this controller.
	 *
	 * @return A node with controller attached.
	 */
	public Object load() {
		Object obj;
		FXMLLoader fxmlLoader = new FXMLLoader(getResource());

		try {
			fxmlLoader.setController(this);
			obj = fxmlLoader.load();
			connect();
		} catch (IOException e) {
			createErrAlert(e, "Failed to load scene");
			return null;
		}

		return obj;
	}

	/**
	 * If the child class needs to connect components this method should be overridden
	 * Intializes extra components after the parent controller has been loaded.
	 * @throws IOException if there is an issue loading an FXML file or connecting components.
	 */
	protected abstract void connect() throws IOException;

	protected void switchWindow(AbstractController controller) {
		controller.getStage().getScene().getStylesheets().add("global-style.css");
		controller.start();
	}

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
		err.printStackTrace();
		alert.showAndWait();
	}

	private void setResource(String path, Class<? extends AbstractController> resourceClass) {
		if (resourceClass == null) {
			resourceClass = this.getClass();
		}
		this.resource = resourceClass.getResource(path);
		assert resource != null;
	}

	/**
	 * @return The resource path for the FXML file of this controller.
	 */
	public URL getResource() {
		return resource;
	}

	public Stage getStage() {
		return stage;
	}
}
