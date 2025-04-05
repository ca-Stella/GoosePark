package project.app;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class AbstractDialog<ReturnType> extends AbstractController {
	private final Stage dialogStage;
	private ReturnType input = null;

	public AbstractDialog(Stage stage, String fxmlPath) {
		super(stage, fxmlPath);
		dialogStage = new Stage();
	}

	public Optional<ReturnType> showAndWait() {
		dialogStage.initModality(Modality.APPLICATION_MODAL);
		dialogStage.setTitle("Edit Profile");

		dialogStage.setScene(new Scene((Parent) load()));
		dialogStage.showAndWait();

		Dialog<ButtonType> d = new Dialog<>();
		d.showAndWait();

		if (input != null) {
			return Optional.of(input);
		} else {
			return Optional.empty();
		}
	}

	protected void close() {
		dialogStage.close();
	}

	protected void closeAndReturn(ReturnType returnValue) {
		input = returnValue;
		close();
	}
}
