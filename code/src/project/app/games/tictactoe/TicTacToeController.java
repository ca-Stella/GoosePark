package project.app.games.tictactoe;

import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.net.Server;
import javafx.scene.control.Button;
import project.data.games.tictactoe.TicTacToeGameLogic;

public class TicTacToeController extends AbstractGameController {
    private TicTacToeGameLogic Game;

	public TicTacToeController(User player, User opponent, Server server) {
		super(player, opponent, server, "");
	}


    public void generateGame() {

    }

    private void handleClick(Button self, int row, int col) {

    }
}
