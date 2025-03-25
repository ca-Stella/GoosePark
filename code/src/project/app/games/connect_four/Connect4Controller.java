package project.app.games.connect_four;

import javafx.scene.control.Button;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.connect_four.Connect4Board;
import project.data.games.connect_four.Connect4GameLogic;
import project.net.Server;

public class Connect4Controller extends AbstractGameController {
    private Connect4GameLogic game;
    private Connect4Board board;

    private Server server;


	public Connect4Controller(User player, User opponent, Server server) {
		super(player,opponent,server,"c4.fxml");
	}

    public void generateGame() {
        board = new Connect4Board();
        String s = "connect 4 rules";
        game = new Connect4GameLogic(board,s);
    }


}
