package project.app;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import project.data.authentication.User;
import project.net.Client;
import project.net.RequestType;

import java.util.ArrayList;

/**
 * ChatController
 *
 * This class is the controller for the chat GUI that allows two players to communicate to one another.
 *
 * @author Fred Dilger
 */
public class ChatController extends AbstractController {
	@FXML private VBox chatVBox;
	@FXML private TextField messageTextField;
	private final ArrayList<ChatMessage> chatHistory = new ArrayList<>();

	public ChatController(Stage stage) {
		super(stage, "chat.fxml");
	}

	/**
	 * Sends the message that is currently in the messageTextField to the server.
	 * Also adds the message to the chatHistory.
	 */
	@FXML
	private void onSendMessage() {
		if (messageTextField.getText().trim().isEmpty()) {
			return; // dont send empty messages
		}

		//todo get rid of this later when we have a better working version hehe uhoh
		TextFlow text = new TextFlow(new Text(messageTextField.getText()));
		text.getStyleClass().add("chatText");
		chatVBox.getChildren().add(text);
//		ChatMessage message = new ChatMessage(Client.getUser(), messageTextField.getText().trim());
		messageTextField.clear();


//		receiveMessage(message);
//		Client.sendChatMessaage(message);
	}

	/**
	 * Receives a message from the opponent through the server and adds it to the chatHistory.
	 * @param message The message that the opponent sent.
	 */
	public void receiveMessage(ChatMessage message) {
		chatHistory.add(message);
		updateChat();
	}

	/**
	 * Updates the chatTextArea to match the chatHistory
	 */
	private void updateChat() {
		TextFlow text = new TextFlow(new Text(chatHistory.getLast().toString()));
		chatVBox.getChildren().add(text);
	}

	public record ChatMessage(User sender, String message) {
		@Override
		public String toString() {
			return String.format("%-16s > %s", sender.getUsername(), message);
		}
	}
}
