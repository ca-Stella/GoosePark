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
import project.net.Client.ChatMessage;
import project.net.Message;
import project.net.MessageType;
import project.net.Observer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * ChatController
 *
 * This class is the controller for the chat GUI that allows two players to communicate to one another.
 *
 * @author Fred Dilger
 */
public class ChatController extends AbstractController implements Observer {
	@FXML private VBox chatVBox;
	@FXML private TextField messageTextField;
	private final ArrayList<ChatMessage> chatHistory = new ArrayList<>();
	private final HashSet<String> chatUsers = new HashSet<>();

	public ChatController(Stage stage, String ... chatUserIDs) {
		super(stage, "chat.fxml");
		this.chatUsers.addAll(List.of(chatUserIDs));
		Client.addObserver(this);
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
		ChatMessage chat = new ChatMessage(Client.getUser(), messageTextField.getText().trim(), chatUsers);
		messageTextField.clear();

		receiveMessage(chat);
		boolean messageSent = Client.sendChatMessage(chat);
		// TODO: tell user that their message failed to sent or smth
	}

	/**
	 * Receives a message from the opponent through the server and adds it to the chatHistory.
	 * @param chat The message that the opponent sent.
	 */
	public void receiveMessage(ChatMessage chat) {
		chatHistory.add(chat);
		showNewMessage(chat);
	}

	/**
	 * Updates the chatTextArea to match the chatHistory
	 */
	private void showNewMessage(ChatMessage chat) {
		TextFlow text = new TextFlow(new Text(chat.toString()));
		chatVBox.getChildren().add(text);
	}

	@Override
	public void update(Message message) {
		if (message.type == MessageType.RECEIVE_CHAT_MESSAGE) {
			ChatMessage chatMessage = (ChatMessage) message.data;
			if (!chatUsers.contains(chatMessage.sender().getUserID())) {
				return;
			}
			receiveMessage(chatMessage);
		}
	}
}
