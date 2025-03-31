package project.app.games.tictactoe;

import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;


public class TicTacToeGameWindowController extends AbstractGameController{

        public TicTacToeGameWindowController(Stage stage, User player, User opponent) {
            super(stage, null, player, opponent, "tictactoe.fxml");
//            FXMLLoader fxmlLoader = new FXMLLoader(TicTacToeController.class.getResource("tictactoe.fxml"));
//            TicTacToeController controller = new TicTacToeController(this);
            //TODO EDIT LATER
        }

        public void generateGame() {

        }

}
