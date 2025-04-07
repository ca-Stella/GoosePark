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
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Observer;

import java.util.ArrayList;

public class ChessUser2 extends Application implements Observer {
    private Stage stage;

    public static void main(String[] args) {
        Client.connectToServer("127.0.0.1", 8080);
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        Client.addObserver(this);
        User user1 = Database.readUserFromDBWithEmail("sillygoose2@hotmail.com");
        User user2 = Database.readUserFromDBWithEmail("cute.goose1@gmail.com");
        if (user1 == null) {
            try {
                user1 = RegisterUser.registerAccount("SillyGoose1", "sillygoose2@hotmail.com", "Sillygoose1!");
                Database.updateUserInfoDB(user1);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        if (user2 == null) {
            try {
                user2 = RegisterUser.registerAccount("CuteGoose1", "cute.goose1@gmail.com", "Cutegoose1!");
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

//        ArrayList<User> users = new ArrayList<>();
//        users.add(user2);
//        users.add(user1);
//        String id = new MatchManager().createMatch(MatchManager.GameType.TIC_TAC_TOE, user1, user2);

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