package project.app.authentication;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.app.AbstractController;
import project.app.profile.ProfileButton;
import project.app.profile.ProfileController;
import project.data.authentication.Database;
import project.data.authentication.LogInUser;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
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

class LogoutButtonTest {
	LogoutButton controller;
	Stage stage;
	public static Thread serverThread;
	public static User user1;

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

		Platform.startup(() -> {});
	}

	@AfterAll
	static void logOutUsers() {
		try {
			user1.logOut();
		} catch (Exception e) {}
	}

	@BeforeEach
	void setUp() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			stage = new Stage();
			stage.setScene(new Scene(new Button()));
			latch.countDown();
		});

		latch.await();
	}

	@Test
	void connect() throws InterruptedException {
		AtomicReference<Object> button = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			button.set(new LogoutButton(stage).load());
			latch.countDown();
		});

		latch.await();

		assertInstanceOf(Button.class, button.get());
	}

	@Test
	void onLogout() throws InterruptedException {
		AtomicReference<AbstractController> actualController = new AtomicReference<>();
		CountDownLatch latch = new CountDownLatch(1);

		Platform.runLater(() -> {
			controller = new LogoutButton(stage);
			controller.load();
			controller.onLogout();
			actualController.set((AbstractController) stage.getScene().getUserData());
			latch.countDown();
		});

		assertTrue(latch.await(5, TimeUnit.SECONDS));
		assertInstanceOf(LogInController.class, actualController.get());
		assertNotEquals(controller, actualController.get());
		assertFalse(user1.getLoginStatus());
	}
}