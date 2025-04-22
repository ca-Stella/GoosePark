package project.app;

import javafx.geometry.Bounds;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.stage.Popup;

public class StatusDecorator {
	private final Control control;
	private final Popup popup;
	private final Label errorLabel;

	enum Status {
		SUCCESS("#eeffee", "#ccffcc"),
		WARNING("#ffffee", "#ffffcc"),
		ERROR("#ffeeee", "#ffcccc");

		private final String backgroundColor;
		private final String borderColor;

		Status(String backgroundColor, String borderColor) {
			this.backgroundColor = backgroundColor;
			this.borderColor = borderColor;
		}
	}

	public StatusDecorator(Control control) {
		this.control = control;
		this.popup = new Popup();
		this.errorLabel = new Label();

		errorLabel.setStyle("-fx-border-width: 1px; -fx-padding: 5px;");

		popup.getContent().add(errorLabel);
		popup.setAutoHide(true);

	}

	private void showStatus(String message, Status status) {
		errorLabel.setStyle("-fx-background-color: "+status.backgroundColor+"; -fx-border-color: "+status.borderColor+";");
		errorLabel.setText(message);

		// Position the popup relative to the text field
		Bounds bounds = control.localToScreen(control.getBoundsInLocal());
		popup.show(control, bounds.getMinX(), bounds.getMaxY() + 2);

		if (status == Status.ERROR) {
			control.setStyle("-fx-border-color: red;");
		}
	}

	public void showSuccess(String message) {
		showStatus(message, Status.SUCCESS);
	}

	public void showWarning(String message) {
		showStatus(message, Status.WARNING);
	}

	public void showError(String message) {
		showStatus(message, Status.ERROR);
	}

	public void hide() {
		popup.hide();
		control.setStyle("");
	}
}
