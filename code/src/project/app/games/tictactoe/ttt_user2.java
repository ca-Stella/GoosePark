package project.app.games.tictactoe;

import javafx.application.Application;
import javafx.stage.Stage;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.util.ArrayList;

public class ttt_user2 extends Application {
    public static void main(String[] args) {
        Client.connectToServer("127.0.0.1", 5000);
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        User user1 = Database.readUserFromDBWithEmail("happygoose1@gmail.com");
        User user2 = Database.readUserFromDBWithEmail("pondismytrack@gmail.com");
        if (user1 == null) {
            try {
                user1 = RegisterUser.registerAccount("HappyGoose", "happygoose1@gmail.com", "Happygoose123!");
                Database.updateUserInfoDB(user1);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        if (user2 == null) {
            try {
                user2 = RegisterUser.registerAccount("AthleticGoose", "pondismytrack@gmail.com", "Athleticgoose123!");
                Database.updateUserInfoDB(user2);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        Client.loginUser(user2);
        ArrayList<User> users = new ArrayList<>();
        users.add(user2);
        users.add(user1);
        String id = new MatchManager().createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2);
        TicTacToeController controller = new TicTacToeController(stage, new MatchManager().getMatch(id));

        controller.start();
    }
}