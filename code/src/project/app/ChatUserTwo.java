package project.app;

import javafx.application.Application;
import javafx.stage.Stage;
import project.data.authentication.Database;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.net.Client;

public class ChatUserTwo extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        User user1 = Database.readUserFromDBWithEmail("test-1@gmail.com");
        User user2 = Database.readUserFromDBWithEmail("test-2@gmail.com");
        if (user1 == null) {
            try {
                user1 = RegisterUser.registerAccount("test-account-1", "test-1@gmail.com", "test-password-1");
                Database.updateUserInfoDB(user1);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        if (user2 == null) {
            try {
                user2 = RegisterUser.registerAccount("test-account-2", "test-2@gmail.com", "test-password-2");
                Database.updateUserInfoDB(user2);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }
        Client.loginUser(user2);
        ChatController controller = new ChatController(stage, user1.getUserID());
        controller.start();
    }
}
