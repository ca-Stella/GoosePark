package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.net.Client;
import project.net.Server;

public class ConnectDialog extends AbstractDialog<Boolean> {
	@FXML private TextField ipTextField;
	@FXML private TextField portTextField;
	ErrorDecorator ipDecorator;
	ErrorDecorator portDecorator;

	public ConnectDialog(Stage stage) {
		super(stage, "connect-dialog.fxml");
	}

	@Override
	protected void connect() {
		ipDecorator = new ErrorDecorator(ipTextField);
		portDecorator = new ErrorDecorator(portTextField);
	}

	@FXML
	void onCancel() {
		close();
	}

	@FXML
	void onConnect() {
		String ip = ipTextField.getText();
		String port = portTextField.getText();
		boolean invalidIP = false;
		boolean invalidPort = false;
		if (ip.matches("([0-9]([0-9]?){2}\\.){3}[0-9]([0-9]?){2}")) {
			String[] addrs = ip.split("\\.");
			for (String addr : addrs) {
				if (Integer.parseInt(addr) > 255) {
					invalidIP = true;
					break;
				}
			}
		} else {
			invalidIP = true;
		}
		if (invalidIP) {
			if (!ip.isBlank()) {
				ipDecorator.showError("Invalid IP address: " + ip);
			}
		} else {
			ipDecorator.hideError();
		}
		if (!port.matches("[0-9]+")) {
			invalidPort = true;
			if (!port.isBlank()) {
				portDecorator.showError("Invalid port number: " + port);
			}
		} else {
			portDecorator.hideError();
		}
		if (invalidPort || invalidIP) {
			return;
		}
		closeAndReturn(Client.connectToServer(ip, Integer.parseInt(port)));
	}
}
