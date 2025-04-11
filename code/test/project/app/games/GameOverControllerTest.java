package project.app.games;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import project.app.AbstractController;
import project.app.MainMenuController;
import project.app.profile.ProfileController;
import project.data.authentication.*;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class GameOverControllerTest extends ApplicationTest {
	GameOverController controller;
	Stage stage;
	GameData data;
	public static Thread serverThread;
	public static User user1;
	public static User user2;
	public static Socket user2Socket;
	public static ObjectInputStream user2ois;
	public static ObjectOutputStream user2oos;
	private static ServerSocket serverSocketTest;

	@BeforeAll
	static void logInUsers() throws IOException {
		serverThread = new Thread(() -> Server.main(new String[0]));
		serverThread.start();
		while (!Client.connectToServer("127.0.0.1", Server.getServerPort())){

		}
		user1 = Database.readUserFromDBWithEmail("abc123@abc.ca");
		if (user1 == null) {
			user1 = RegisterUser.registerAccount("Test123", "abc123@abc.ca", "123456!"); // i changed the user name to be of length greater than 6 because the code wont work
		}
		LogInUser.login("abc123@abc.ca", "123456!");
		user2 = Database.readUserFromDBWithEmail("abc456@abc.ca");
		LogInUser.login("abc123@abc.ca", "123456!");
		if (user2 == null) {
			user2 = RegisterUser.registerAccount("Test456", "abc456@abc.ca", "123456!");
		}

		user2Socket = new Socket("127.0.0.1", Server.getServerPort());
		user2oos = new ObjectOutputStream(user2Socket.getOutputStream());
		user2oos.flush();
		user2ois = new ObjectInputStream(user2Socket.getInputStream());

		user2oos.writeObject(new Message(MessageType.LOGIN, user2));

		try {
			Message ack = (Message) user2ois.readObject();
			assertEquals(MessageType.ACKNOWLEDGEMENT, ack.type);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		Platform.startup(() -> {});
	}

	@AfterAll
	static void logOutUsers() throws IOException {
		user1.logOut();
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		data = new GameData(GameData.GameResult.DRAW, "CHSgameID1", 0, user2.getUserID());
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			controller = new GameOverController(stage, data);
			controller.start();
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		GameData dataWin = new GameData(GameData.GameResult.WIN, "CHSgameID1", 1, user2.getUserID());
		GameData dataLose = new GameData(GameData.GameResult.DEFEAT, "CHSgameID1", -1, user2.getUserID());
		CountDownLatch latch = new CountDownLatch(1);

		AtomicReference<Object> win = new AtomicReference<>();
		AtomicReference<Object> lose = new AtomicReference<>();

		Platform.runLater(() -> {
			win.set(new GameOverController(stage, dataWin).load());
			lose.set(new GameOverController(stage, dataLose).load());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertNotNull(win);
		assertNotNull(lose);
	}

	@Test
	void onPlayAgain() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameOverController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onPlayAgain();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(GameSelectMenuController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}

	@Test
	void onMainMenu() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		assertNotNull(stage.getScene());
		actualController.set((AbstractController) stage.getScene().getUserData());
		assertInstanceOf(GameOverController.class, actualController.get());
		assertEquals(controller, actualController.get());

		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller.onMainMenu();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		// Wait up to 5 seconds for Platform.runLater to complete
		assertTrue(latch.await(5, TimeUnit.SECONDS));

		assertInstanceOf(MainMenuController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
	}
}