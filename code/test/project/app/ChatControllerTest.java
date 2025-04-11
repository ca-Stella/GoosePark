package project.app;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;

import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

class ChatControllerTest extends ApplicationTest {
	ChatController controller;
	Stage stage;

	@BeforeEach
	void setUp() throws InterruptedException {
		WaitForAsyncUtils.waitForFxEvents();
		CountDownLatch latch = new CountDownLatch(1);

		// Run the JavaFX setup on the JavaFX Application Thread
		Platform.runLater(() -> {
			stage = new Stage();
			controller = new ChatController(stage, "user1", "user2");
			controller.start();
			latch.countDown();  // Count down the latch when done
		});

		// Wait for the latch to count down (i.e., for Platform.runLater to finish)
		latch.await();
	}

	@Test
	void update() {
		HashSet<String> recipientUsers = new HashSet<>();
		recipientUsers.add("test-user");
		assertTrue(controller.getChatHistory().isEmpty());
		Client.ChatMessage message1 = new Client.ChatMessage("user1", "user1", "from user1", recipientUsers);
		Client.ChatMessage message2 = new Client.ChatMessage("user2", "user2", "from user2", recipientUsers);
		Client.ChatMessage message3 = new Client.ChatMessage("user3", "user3", "from user3", recipientUsers);

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.update(new Message(MessageType.RECEIVE_CHAT_MESSAGE, message1));
			assertEquals(message1, controller.getChatHistory().get(0));
			controller.update(new Message(MessageType.RECEIVE_CHAT_MESSAGE, message2));
			assertEquals(message1, controller.getChatHistory().get(0));
			assertEquals(message2, controller.getChatHistory().get(1));
			// send a message not meant for this chat
			controller.update(new Message(MessageType.RECEIVE_CHAT_MESSAGE, message3));
			assertEquals(2, controller.getChatHistory().size());
			assertEquals(message1, controller.getChatHistory().get(0));
			assertEquals(message2, controller.getChatHistory().get(1));
			latch.countDown();
		});
	}

	@Test
	void onSendMessage() {
		assertTrue(controller.getChatHistory().isEmpty());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			// nothing is entered in the chatbox so it should not send anything
			controller.onSendMessage();
			assertTrue(controller.getChatHistory().isEmpty());

			// can't really modify the TestField since it's private so this is as good as we get
			latch.countDown();
		});
	}
}