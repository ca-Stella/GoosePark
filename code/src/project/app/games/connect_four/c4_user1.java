package project.app.games.connect_four;

import javafx.application.Application;
import javafx.stage.Stage;
import project.app.ChatController;
import project.app.games.tictactoe.TicTacToeController;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.*;

public class c4_user1 extends Application implements Observer{
        private Stage stage;
        public static void main(String[] args) {
            Client.connectToServer("127.0.0.1", Server.getServerPort());
            launch(args);
        }

        @Override
        public void start(Stage stage) throws Exception {
            this.stage = stage;
            Client.addObserver(this);
            //is this adding a user to the dtb?

            User user1 = Database.readUserFromDBWithEmail("Sallygoose1@gmail.com");
            if (user1 == null) {
                try {
                    user1 = RegisterUser.registerAccount("Sallygoose1", "Sallygoose1@gmail.com", "Password124!");
                    Database.updateUserInfoDB(user1);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    return;
                }
            }

            Client.loginUser(user1);
            ChatController controller = new ChatController(stage, user1.getUserID());
            controller.start();
            Client.joinQueue(user1, MatchManager.GameType.CONNECT4);


        }

        @Override
        public void update(Message message) {
            if (message.type == MessageType.MATCH_CREATED){
                System.out.println("Instance 1");
                Match match = (Match) message.data;
                Connect4Controller controller = new Connect4Controller(stage, match);
                controller.start();

            }
        }
    }


