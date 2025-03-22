package project.app.games.tictactoe;

import project.app.games.AbstractGameController;
import project.data.profile.User;
import project.net.Server;

public class TicTacToeController extends AbstractGameController {
	public TicTacToeController(User player, User opponent, Server server) {
		super(player, opponent, server, "");
	}
}
