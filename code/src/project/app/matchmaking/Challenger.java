package project.app.matchmaking;

import javafx.application.Application;
import javafx.stage.Stage;
import project.app.ChatController;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.*;

import java.util.Optional;

public class Challenger extends Application implements Observer {
    private Stage stage;
    public static void main(String[] args) {
        Client.connectToServer("127.0.0.1", Server.getServerPort());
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
        User user1 = RegisterUser.registerAccount("CuriousGoose", "CG@gmail.com", "Password124!");
        User user2 = RegisterUser.registerAccount("Sad", "SadGoose@gmail.com", "Password123!");

        Client.loginUser(user1);
        ChatController controller = new ChatController(stage, user1.getUserID());
        controller.start();
        Client.challengePlayer(new Client.ChallengeRequest(user1.getUserID(), user2.getUserID(), MatchManager.GameType.TIC_TAC_TOE));
    }

    @Override
    public void update(Message message) {

    }

//    @Override
//    public void update(Message message) {
//        if (message.type == MessageType.CHALLENGE_PLAYER) {
//            Client.ChallengeRequest request = (Client.ChallengeRequest) message.data;
//
//            // check that this user is the target of the request
//            if (!request.targetID().equals(Client.getUser().getUserID())) {
//                return;
//            }
//
//            try {
//                AbstractDialog<Boolean> challengeRequestDialog = new AcceptChallengeDialog(stage,
//                        Database.readUserFromDBWithUID(request.senderID()), request.gameType());
//
//                Optional<Boolean> response = challengeRequestDialog.showAndWait();
//
//                if (response.isPresent() && response.get() == Boolean.TRUE) { // TODO: if they accepted tell the match manager to put them and the opponent into a match idk
//                    System.out.println("Challenge accepted");
//
//                }
//            } catch (Exception e) {
//                System.out.println(e);
//            }
//        }
//    }
}