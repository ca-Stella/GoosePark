package project.app;

import javafx.geometry.Bounds;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.stage.Popup;

public class ErrorDecorator {
	private final Control control;
	private final Popup popup;
	private final Label errorLabel;

	public ErrorDecorator(Control control) {
		this.control = control;
		this.popup = new Popup();
		this.errorLabel = new Label();

		errorLabel.setStyle("-fx-background-color: #ffeeee; -fx-border-color: #ffcccc; " +
			"-fx-border-width: 1px; -fx-padding: 5px;");

		popup.getContent().add(errorLabel);
		popup.setAutoHide(true);
	}

	public void showError(String message) {
		errorLabel.setText(message);

		// Position the popup relative to the text field
		Bounds bounds = control.localToScreen(control.getBoundsInLocal());
		popup.show(control, bounds.getMinX() + 20, bounds.getMaxY() + 2);

		control.setStyle("-fx-border-color: red;");
	}

	public void hideError() {
		popup.hide();
		control.setStyle("");
	}
}
