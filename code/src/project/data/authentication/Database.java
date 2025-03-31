package project.data.authentication;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import project.data.matchmaking.MatchManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

public class Database {

    private static Firestore initDB() {
        // Use a service account
        try {
            InputStream serviceAccount = new FileInputStream("src/main/resources/seng300-w25-db-firebase-adminsdk-fbsvc-b24bed2551.json");
            GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(credentials)
                    .build();
            FirebaseApp.initializeApp(options);

            Firestore db = FirestoreClient.getFirestore();
            System.out.println("Firestore initialized successfully!");

            return db;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * This method adds a new user to the database. Autheniaction's methods first have to make a user then
     * call this method for it to be added to the database. It takes in the new user that was created as
     * a parameter. Returns a boolean value, false if adding the user was unsuccessful.
     *
     * @param user The new user created by the authenication team's code
     * @return Boolean value that signifies whether adding the user was successful
     * */
    public static boolean addUserToDB(User user) {
        return false;
    }

    /**
     * Looks up user in the database. Takes in a User object as param, it really only needs the username attribute
     * when the method is called. The method then makes a request to the DB using the username and then the DB returns
     * the rest of the attributes that the user should have. With the information from the DB the user object is editted
     * and returned.
     *
     * @param userID The username of the user to read from the DB
     * @return The user object with new information from the DB
     * */
    public static User readUserFromDBWithUID(String userID) {
        try {
            Firestore db = initDB();
            DocumentReference docRef = db.collection("users").document(userID);
            // asynchronously retrieve the document
            ApiFuture<DocumentSnapshot> future = docRef.get();

            // future.get() blocks on response
            DocumentSnapshot document = future.get();


            if (document.exists()) {
                Map<String, Object> resp = document.getData();

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        (String)userID);

                user.setAccountLockedStatus((boolean)resp.get("locked_out"));
                user.setElo(MatchManager.GameType.CHESS, (int)resp.get("CHE_elo"));
                user.setElo(MatchManager.GameType.CONNECT4, (int)resp.get("CT4_elo"));
                user.setElo(MatchManager.GameType.TIC_TAC_TOE, (int)resp.get("TTT_elo"));

                ArrayList<String> myList = document.get("myField", ArrayList.class);



//                user.setGameHistory();

            } else {
                System.out.println("No such document!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    private static ArrayList<String> parseArr(String stringArr) {


    }

    /**
     * Returns an ArrayList of all users in the database.
     *
     * @return The ArrayList with User objects, contains all users in DB
     * */
    public static ArrayList<User> readAllUsersFromDB() {
        return null;
    }

    /**
     * Looks up user in the database. Takes in a User object as param, the user to be editted on the DB. The method then
     * updates the user information on the DB. The method then returns a boolean value indicating whether the update
     * was successful, false if unsuccessful.
     *
     * @param user The user object with new information that needs to be updated on the DB
     * @return Boolean value indicating whether the update was successful, false if unsuccessful.
     * */
    public static boolean updateUserInfoDB(User user) {
        return false;
    }
}
