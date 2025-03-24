package project.app.games.tictactoe;

import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.tictactoe.TicTacToeMiniBoard;
import project.net.Server;
import javafx.scene.control.Button;
import project.data.games.tictactoe.TicTacToeGameLogic;

public class TicTacToeController extends AbstractGameController {
    private TicTacToeGameLogic Game;

	public TicTacToeController(User player, User opponent, Server server) {
		super(player, opponent, server, "");
	}


    public void generateGame() {
//        for (int i = 0; i < 3){
//            for (int j = 0; j < 3){
//                parent = new TicTacToeMiniBoard();
//                for (int k = 0; k < 3){
//                    for (int l = 0; l < 3){
//                        button = new Button();
//                        button.setOnClick(handleClick(button, parent, k, l));
//                    }
//                }
//            }
//        }
    }

    private void handleClick(Button self, TicTacToeMiniBoard parent, int row, int col) {
//        parent.placePiece(Position(row*3+col, row, col));
//        game.playTurn();
    }
}
