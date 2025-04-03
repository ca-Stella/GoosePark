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


    /**
     *
     */
//    private void handleClick(Button self, TicTacToeMiniBoard parent, int row, int col) {
//
//    }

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
    public void showInvalidMove() {
        //TODO CODE IMPLEMENTATION
    }
}
