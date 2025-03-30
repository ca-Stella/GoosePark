package project.app.games.connect_four;

import javafx.stage.Stage;
import project.app.AbstractController;
import javafx.scene.control.Button;
import project.data.games.connect_four.Connect4GameLogic;

public class Connect4Controller extends AbstractController {
    private Connect4GameLogic game;

	public Connect4Controller(Stage stage) {
		super(stage, "");
	}

    public void generateGame() {

    }

    private void handleClick(Button self, int row, int col) {

    }

}
