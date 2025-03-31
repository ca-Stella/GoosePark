package project.app.games.tictactoe;

import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;


public class TicTacToeGameWindowController extends AbstractGameController{

        public TicTacToeGameWindowController(Stage stage, User player, User opponent) {
            super(stage, null, player, opponent, "tictactoe.fxml");
            //TODO EDIT LATER

        }

        public void generateGame() {

        }

}
