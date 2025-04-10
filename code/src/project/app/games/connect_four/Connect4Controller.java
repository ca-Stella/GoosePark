package project.app.games.connect_four;

import javafx.stage.Stage;
import project.app.AbstractController;
import javafx.scene.control.Button;
import project.app.games.AbstractGameController;
import project.data.games.connect_four.Connect4GameLogic;
import project.data.matchmaking.Match;

public class Connect4Controller extends AbstractGameController {
	private Connect4GameLogic game;

	public Connect4Controller(Stage stage, Match match) {
		super(stage, "", match);
	}

	public void generateGame() {

	}

	private void handleClick(Button self, int row, int col) {

	}

	@Override
	protected void initialize() {

	}
}
