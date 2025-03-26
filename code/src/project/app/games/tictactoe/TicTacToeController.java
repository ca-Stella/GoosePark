package project.app.games.tictactoe;

import javafx.scene.layout.GridPane;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.tictactoe.TicTacToeMiniBoard;
import project.net.Observer;
import project.net.Server;
import javafx.scene.control.Button;
import project.data.games.tictactoe.TicTacToeGameLogic;

public class TicTacToeController extends AbstractGameController implements Observer {
    private TicTacToeGameLogic Game;
    private GridPane grid;

	public TicTacToeController(User player, User opponent, Server server) {
		super(player, opponent, server, "");
        // Decide X and O players.
	}

    public void initialize() {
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

    /**
     *
     */
    private void handleClick(Button self, TicTacToeMiniBoard parent, int row, int col) {

    }

    /**
     * Takes input from the network in the form of a string and creates a MoveInfo object.
     * @param object The input from the network.
     */
    @Override
    public void update(Object object) {

    }

    /**
     * Sends a message through the network.
     * @param string the message to send
     */
    protected void sendToNet(String string) {

    }

    /**
     * Swaps two GridPanes.
     */
    protected void swap(){

    }

    /**
     * This method shows the user that the move they made was an invalid move.
     */
    protected void showInvalidMove() {
        //TODO CODE IMPLEMENTATION
    }
}
