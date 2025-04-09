package project.app.games.tictactoe;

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

public class ttt_user2 extends Application implements Observer {
    private Stage stage;

    public static void main(String[] args) {
        Client.connectToServer("127.0.0.1", 5000);
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        Client.addObserver(this);
//        User user1 = Database.readUserFromDBWithEmail("cheerfulgoose@hotmail.com");
//        User user2 = Database.readUserFromDBWithEmail("frustratedg@gmail.com");
//        if (user1 == null) {
//            try {
//                user1 = RegisterUser.registerAccount("CheerfulGoose", "cheerfulgoose@hotmail.com", "Password123!");
//                Database.updateUserInfoDB(user1);
//            } catch (Exception e) {
//                System.out.println(e.getMessage());
//                return;
//            }
//        }
//        if (user2 == null) {
//            try {
//                user2 = RegisterUser.registerAccount("FrustratedGoose", "goose.frstrtd@gmail.com", "Grrr01!");
//                Database.updateUserInfoDB(user2);
//            } catch (Exception e) {
//                System.out.println(e.getMessage());
//                return;
//            }
//        }
        User user2 = RegisterUser.registerAccount("MadGoose", "MadGoose@gmail.com", "Password124!");
        Client.loginUser(user2);
        ChatController controller = new ChatController(stage, user2.getUserID());
        controller.start();
        Client.joinQueue(user2, MatchManager.GameType.TIC_TAC_TOE);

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
            TicTacToeController controller = new TicTacToeController(stage, match);
            controller.start();
        }
    }
}