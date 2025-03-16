package project.app.games;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GameMenuControllerTest {

	private static GameMenuController controller;
	private static Server server;
	private static User player;
	private static Stage stage;


	@BeforeAll
	static void init() throws IOException {
		server = new Server();
		player = new User();

//		server.addOnlinePLayer(player);
		controller = new GameMenuController(server, player);

		stage = new Stage();
		FXMLLoader fxmlLoader = new FXMLLoader(controller.getClass().getResource("game-menu-view.fxml"));
		fxmlLoader.setController(controller);

		Scene scene = new Scene(fxmlLoader.load(), 320, 240);
		stage.setScene(scene);
	}

	@BeforeEach
	void setUp() {

	}

	@AfterAll
	static void tearDown() {
//		server.removeOnlinePlayer(player);
	}

	@Test
	void start() {

	}

	@Test
	void onLogout() {
		assertTrue(server.getOnlinePlayers().contains(player));
		Scene gameMenuScene = stage.getScene();

		controller.onLogout();

		assertFalse(server.getOnlinePlayers().contains(player));
		assertNotEquals(gameMenuScene, stage.getScene());
	}

	@Test
	void onChallengePlayer() {
	}

	@Test
	void onJoinQueue() {
	}

	@Test
	void onSelectTicTacToe() {
	}

	@Test
	void onSelectConnect4() {
	}

	@Test
	void onSelectChess() {
	}
}