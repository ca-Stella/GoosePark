package project.app.games.tictactoe;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;

import java.io.IOException;
import java.util.Objects;


/**
 * TicTacToe
 *
 * This is the running application for the tic-tac-toe game, associated with TicTacToeController.
 *
 * @author Stella Heo
 * @version 1.0
 */
public class TicTacToe extends Application {

    public static final String version = "1.0";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TicTacToe.class.getResource("tictactoe.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("TTT (v1)");

        stage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles.css")).toExternalForm()); // add css according to lecture
        stage.show();
    }

    /*
    //        TicTacToeController controller = new TicTacToeController(stage, null, null) {
        TicTacToeController controller = new TicTacToeController() {
        }; // stage, stage, null
//        FXMLLoader fxmlLoader = new FXMLLoader(controller.getGameResource());
//        fxmlLoader.setController(controller);
//        FXMLLoader fxmlLoader = new FXMLLoader(TicTacToe.class.getResource("tictactoe.fxml"));
//        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("TTT (v1)");

//        stage.setScene(scene);
//        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles.css")).toExternalForm()); // add css according to lecture
        stage.show();
     */
}