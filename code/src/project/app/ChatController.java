package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

/**
 * ChatController
 *
 * This class is the controller for the chat GUI that allows two players to communicate to one another.
 *
 * @author Fred Dilger
 */
public class ChatController extends AbstractController {
	@FXML private TextArea chatTextArea;
	@FXML private TextField messageTextField;
	private final ArrayList<String> chatHistory = new ArrayList<>();

	public ChatController() {
		super("chat.fxml");
	}

	/**
	 * Sends the message that is currently in the messageTextField to the server.
	 * Also adds the message to the chatHistory.
	 */
	@FXML
	private void onSendMessage() {

	}

	/**
	 * Receives a message from the opponent through the server and adds it to the chatHistory.
	 * @param message The message that the opponent sent.
	 */
	public void receiveMessage(String message) {

	}

	/**
	 * Updates the chatTextArea to match the chatHistory
	 */
	private void updateChat() {

	}
}
