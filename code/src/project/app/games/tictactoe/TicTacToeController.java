package project.app.games.tictactoe;

import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.net.Server;
import javafx.scene.control.Button;
import project.data.games.tictactoe.TicTacToeGameLogic;

public class TicTacToeController extends AbstractGameController {
    private TicTacToeGameLogic Game;

	public TicTacToeController(Stage stage, Match match) {
		super(stage, "tictactoe.fxml", match);
	}


    public void generateGame() {

    }

    private void handleClick(Button self, int row, int col) {

    }
}
