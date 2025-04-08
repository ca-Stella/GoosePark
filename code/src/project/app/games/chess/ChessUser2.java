package project.app.games.chess;

import javafx.application.Application;
import javafx.stage.Stage;
import project.app.ChatController;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.data.matchmaking.QueueManager;
import project.net.*;

import java.util.ArrayList;

public class ChessUser2 extends Application implements Observer {
    private Stage stage;

    public static void main(String[] args) {
        Client.connectToServer("127.0.0.1", Server.getServerPort());
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        Client.addObserver(this);
          User user2 = Database.readUserFromDBWithEmail("angrygoose1@gmail.com");
        if (user2 == null) {
            try {
                user2 = RegisterUser.registerAccount("AngryGoose", "angrygoose1@gmail.com", "Passowrd123!");
                Database.updateUserInfoDB(user2);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        Client.loginUser(user2);
        ChatController controller = new ChatController(stage, user2.getUserID());
        controller.start();
        Client.joinQueue(user2, MatchManager.GameType.CHESS);
    }

    @Override
    public void update(Message message) {
        if (message.type == MessageType.MATCH_CREATED){
            System.out.println("(2)");
            Match match = (Match) message.data;
            ChessController controller = new ChessController(stage, match);
            controller.start();
        }
    }
}