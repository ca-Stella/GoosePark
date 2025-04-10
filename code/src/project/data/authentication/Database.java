package project.data.authentication;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.auth.oauth2.GoogleCredentials;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import project.data.matchmaking.MatchManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.*;
import java.util.concurrent.ExecutionException;

public class Database {

    private static final String DB_NAME = "users";

    private static Firestore db = null;

    private static Firestore initDB() {
        // Use a service account
        try {
            if (FirebaseApp.getApps().isEmpty()) {  // Check if no FirebaseApp exists
                File file = new File("code/resources/project/app/testing-seng300-firebase-adminsdk-fbsvc-9c97a9a1d7.json");
                InputStream serviceAccount = new FileInputStream(file);
                GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
                FirebaseOptions options = new FirebaseOptions.Builder()
                        .setCredentials(credentials)
                        .build();
                FirebaseApp.initializeApp(options);

                db = FirestoreClient.getFirestore();
                System.out.println("Firestore initialized successfully!");
            }

            return db;
        } catch (IOException e) {
            System.out.println("initDB: " + e);
            return null;
        }
    }

    /**
     * This method creates a userID string for the user to be identified with. Should be called first, then user
     * is instantiated (assigning the made userID), then the Database.addUserToDB() function should be called on the
     * user.
     *
     * @return String that is the generated userID, this is also the "Document ID" in the DB
     * */
    protected static String generateUserID() {
        db = initDB();

        DocumentReference addedDocRef = db.collection(DB_NAME).document();

        return addedDocRef.getId();
    }

    /**
     * This method deletes a user from the DB provided the userID
     *
     * @param userID String, userID of the user that needs to be deleted
     * @return String, userID of the user that needs to be deleted
     * */
    protected static String deleteUserFromDB(String userID) {
        try {
            db = initDB();

            ApiFuture<WriteResult> writeResult = db.collection(DB_NAME).document(userID).delete();
            System.out.println("Document deleted at: " + writeResult.get().getUpdateTime());

            return userID;
        } catch (Exception e) {
            System.out.println("deleteUserFromDB " + e);
            return null;
        }

    }

    /**
     * USE ONLY FOR TESTING PURPOSES. Deletes all Users in the DB.
     *
     * @return Boolean, returns true if all users have been deleted successfully
     * */
    protected static boolean testingOnly_deleteAllUsersFromDB() {
        try {
            db = initDB();

            // asynchronously retrieve all documents
            ApiFuture<QuerySnapshot> future = db.collection(DB_NAME).get();

            // gets all documents in collection
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            // adds all users in DB to a list to return
            for (QueryDocumentSnapshot document : documents) {
                deleteUserFromDB(document.getId());
            }

            return true;
        } catch (Exception e) {
            System.out.println("testingOnly_deleteAllUsersFromDB " + e);
            return false;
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
    protected static boolean addUserToDB(User user) {
        try {
            db = initDB();

            // Create a Map to store the data we want to set
            Map<String, Object> docData = new HashMap<>();
            docData.put("user_name", user.getUsername());
            docData.put("email", user.getEmail());
            docData.put("password", user.getPassword());
            docData.put("locked_out", user.getAccountLockedStatus());
            docData.put("CHE_elo", user.getElo(MatchManager.GameType.CHESS));
            docData.put("CT4_elo", user.getElo(MatchManager.GameType.CONNECT4));
            docData.put("TTT_elo", user.getElo(MatchManager.GameType.TIC_TAC_TOE));
            docData.put("isLoggedin", user.getLoginStatus());
            docData.put("currentAvatar", user.getCurrentAvatar());
            docData.put("numberOfLoginAttempts", user.getNumberOfLoginAttempts());

            ArrayList<String> gameStringArr = new ArrayList<>();

            for (int i = 0; i < user.getGameHistory().size(); i++) {
                GameData gameDataObj = user.getGameHistory().get(i);
                String strToAdd = "";
                switch (gameDataObj.getGameResult()){
                    case WIN ->  strToAdd = gameDataObj.getGameID() + "|W|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                    case DEFEAT -> strToAdd = gameDataObj.getGameID() + "|L|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                    case DRAW -> strToAdd = gameDataObj.getGameID() + "|D|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                }

                gameStringArr.add(strToAdd);

            }

            docData.put("history", gameStringArr);
            docData.put("friends", user.getFriendsList());
            docData.put("pendingFriendRequests", user.getFriendRequests());

            // Overwrites existing document (asynchronously) in collection "user" with userID
            ApiFuture<WriteResult> future = db.collection(DB_NAME).document(user.getUserID()).set(docData);

            System.out.println("Update time : " + future.get().getUpdateTime());

            return true;

        } catch (Exception e) {
            System.out.println("addUserToDB " + e);
            return false;
        }


    }

    /**
     * Looks up user in the database. Takes in the userID as param. The method then makes a request to the DB using the
     * username and then the DB returns the rest of the attributes that the user should have. With the information from
     * the DB a new user object is made and returned.
     *
     * @param userID The username of the user to read from the DB
     * @return A new user object with new information from the DB
     * */
    public static User readUserFromDBWithUID(String userID) {
        try {
            db = initDB();
            DocumentReference docRef = db.collection(DB_NAME).document(userID);
            // asynchronously retrieve the document
            ApiFuture<DocumentSnapshot> future = docRef.get();

            DocumentSnapshot document = future.get();

            if (document.exists()) {
                Map<String, Object> resp = document.getData();

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        (String)userID);

                user.setAccountLockedStatus((boolean)resp.get("locked_out"));
                user.setElo(MatchManager.GameType.CHESS, ((Long) resp.get("CHE_elo")).intValue());
                user.setElo(MatchManager.GameType.CONNECT4, ((Long) resp.get("CT4_elo")).intValue());
                user.setElo(MatchManager.GameType.TIC_TAC_TOE, ((Long) resp.get("TTT_elo")).intValue());
                user.setLoginStatus((boolean)resp.get("isLoggedin"));
                switch ((String)resp.get("currentAvatar")){
                    case "GOOSE_KNIFE" -> user.setProfileAvatar(ProfileAvatar.GOOSE_KNIFE);
                    case "GOOSE_GLASSES" -> user.setProfileAvatar(ProfileAvatar.GOOSE_GLASSES);
                    case "BLUSHY" -> user.setProfileAvatar(ProfileAvatar.BLUSHY);
                    case "BENT_NECK_GOOSE_BLUSH" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE_BLUSH);
                    case "BENT_NECK_GOOSE" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);
                    case "ANGWY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.ANGWY_GOOSE);
                    case "GOTH_GOOSE"-> user.setProfileAvatar(ProfileAvatar.GOTH_GOOSE);
                    case "MUSTACHE_GOOSE"-> user.setProfileAvatar(ProfileAvatar.MUSTACHE_GOOSE);
                    case "SLEEPY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SLEEPY_GOOSE);
                    case "SWIMMING_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SWIMMING_GOOSE);
                    default -> user.setProfileAvatar(ProfileAvatar.GOOSE_TOKEN_BLUE);
                }
                user.setNumberOfLoginAttempts(((Long) resp.get("numberOfLoginAttempts")).intValue());

                ArrayList<String> historyList = (ArrayList<String>) resp.get("history");
                for (String game : historyList) {
                    String[] historySplit = game.split("\\|");

                    GameData.GameResult gameResult = null;

                    switch (historySplit[1]) {
                        case "W"-> gameResult = GameData.GameResult.WIN;
                        case "L"-> gameResult = GameData.GameResult.DEFEAT;
                        case "D"-> gameResult = GameData.GameResult.DRAW;
                    }

                    GameData gameData = new GameData(gameResult, historySplit[0], Integer.parseInt(historySplit[2]),
                            historySplit[3]);

                    user.setGameHistory(gameData);
                }

                ArrayList<String> friendsList = (ArrayList<String>) resp.get("friends");
                for (String friendID : friendsList) {
                    user.addFriend(friendID);
                }

                ArrayList<String> pendingFriendsList = (ArrayList<String>) resp.get("pendingFriendRequests");
                for (String friendID : pendingFriendsList) {
                    user.addFriendRequest(friendID);
                }

                return user;

            } else {
                System.out.println("That user does not exist!");
                return null;
            }
        } catch (Exception e) {
            System.out.println("readUserFromDBWithUID " + e);
            return null;
        }
    }

    /**
     * Looks up user in the database. Takes in the email as param. The method then makes a request to the DB using the
     * username and then the DB returns the rest of the attributes that the user should have. With the information from
     * the DB a new user object is made and returned.
     *
     * @param email The email of the user to read from the DB
     * @return A new user object with new information from the DB
     * */
    public static User readUserFromDBWithEmail(String email) {
        try {
            db = initDB();

            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email is null or empty.");
                return null;
            }

            ApiFuture<QuerySnapshot> future = db.collection(DB_NAME)
                    .whereEqualTo("email", email)
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            if (documents.size() == 0) {
                System.out.println("No user found with this email.");
                return null;
            } else if (documents.size() > 1) {
                System.out.println("Multiple users found with this email.");
                return null;
            }

            DocumentSnapshot document = documents.get(0);
            String userID = document.getId();

            if (document.exists()) {
                Map<String, Object> resp = document.getData();

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        (String)userID);

                user.setAccountLockedStatus((boolean)resp.get("locked_out"));
                user.setElo(MatchManager.GameType.CHESS, ((Long) resp.get("CHE_elo")).intValue());
                user.setElo(MatchManager.GameType.CONNECT4, ((Long) resp.get("CT4_elo")).intValue());
                user.setElo(MatchManager.GameType.TIC_TAC_TOE, ((Long) resp.get("TTT_elo")).intValue());
                user.setLoginStatus((boolean)resp.get("isLoggedin"));
                switch ((String)resp.get("currentAvatar")){
                    case "GOOSE_KNIFE" -> user.setProfileAvatar(ProfileAvatar.GOOSE_KNIFE);
                    case "GOOSE_GLASSES" -> user.setProfileAvatar(ProfileAvatar.GOOSE_GLASSES);
                    case "BLUSHY" -> user.setProfileAvatar(ProfileAvatar.BLUSHY);
                    case "BENT_NECK_GOOSE_BLUSH" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE_BLUSH);
                    case "BENT_NECK_GOOSE" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);
                    case "ANGWY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.ANGWY_GOOSE);
                    case "GOTH_GOOSE"-> user.setProfileAvatar(ProfileAvatar.GOTH_GOOSE);
                    case "MUSTACHE_GOOSE"-> user.setProfileAvatar(ProfileAvatar.MUSTACHE_GOOSE);
                    case "SLEEPY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SLEEPY_GOOSE);
                    case "SWIMMING_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SWIMMING_GOOSE);
                    default -> user.setProfileAvatar(ProfileAvatar.GOOSE_TOKEN_BLUE);
                }
                user.setNumberOfLoginAttempts(((Long) resp.get("numberOfLoginAttempts")).intValue());

                ArrayList<String> historyList = (ArrayList<String>) resp.get("history");
                for (String game : historyList) {
                    String[] historySplit = game.split("\\|");

                    GameData.GameResult gameResult = switch (historySplit[1]) {
                        case "W" -> GameData.GameResult.WIN;
                        case "L" -> GameData.GameResult.DEFEAT;
                        case "D" -> GameData.GameResult.DRAW;
                        default -> null;
                    };

                    GameData gameData = new GameData(gameResult, historySplit[0], Integer.parseInt(historySplit[2]),
                            historySplit[3]);

                    user.setGameHistory(gameData);
                }

                ArrayList<String> friendsList = (ArrayList<String>) resp.get("friends");
                for (String friendID : friendsList) {
                    user.addFriend(friendID);
                }

                ArrayList<String> pendingFriendsList = (ArrayList<String>) resp.get("pendingFriendRequests");
                for (String friendID : pendingFriendsList) {
                    user.addFriendRequest(friendID);
                }

                return user;

            } else {
                System.out.println("That user does not exist!");
                return null;
            }
        } catch (Exception e) {
            System.out.println("readUserFromDBWithEmail " + e);
            return null;
        }

    }

    /**
     * Looks up user in the database. Takes in the email as param. The method then makes a request to the DB using the
     * username and then the DB returns the rest of the attributes that the user should have. With the information from
     * the DB a new user object is made and returned.
     *
     * @param username The email of the user to read from the DB
     * @return A new user object with new information from the DB
     * */
    public static User readUserFromDBWithUsername(String username) {
        try {
            db = initDB();

            if (username == null || username.trim().isEmpty()) {
                System.out.println("Username is null or empty.");
                return null;
            }

            ApiFuture<QuerySnapshot> future = db.collection(DB_NAME)
                    .whereEqualTo("user_name", username)
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            if (documents.size() == 0) {
                System.out.println("No user found with this username.");
                return null;
            } else if (documents.size() > 1) {
                System.out.println("Multiple users found with this username.");
                return null;
            }

            DocumentSnapshot document = documents.get(0);
            String userID = document.getId();

            if (document.exists()) {
                Map<String, Object> resp = document.getData();

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        (String)userID);

                user.setAccountLockedStatus((boolean)resp.get("locked_out"));
                user.setElo(MatchManager.GameType.CHESS, ((Long) resp.get("CHE_elo")).intValue());
                user.setElo(MatchManager.GameType.CONNECT4, ((Long) resp.get("CT4_elo")).intValue());
                user.setElo(MatchManager.GameType.TIC_TAC_TOE, ((Long) resp.get("TTT_elo")).intValue());
                user.setLoginStatus((boolean)resp.get("isLoggedin"));
                switch ((String)resp.get("currentAvatar")){
                    case "GOOSE_KNIFE" -> user.setProfileAvatar(ProfileAvatar.GOOSE_KNIFE);
                    case "GOOSE_GLASSES" -> user.setProfileAvatar(ProfileAvatar.GOOSE_GLASSES);
                    case "BLUSHY" -> user.setProfileAvatar(ProfileAvatar.BLUSHY);
                    case "BENT_NECK_GOOSE_BLUSH" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE_BLUSH);
                    case "BENT_NECK_GOOSE" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);
                    case "ANGWY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.ANGWY_GOOSE);
                    case "GOTH_GOOSE"-> user.setProfileAvatar(ProfileAvatar.GOTH_GOOSE);
                    case "MUSTACHE_GOOSE"-> user.setProfileAvatar(ProfileAvatar.MUSTACHE_GOOSE);
                    case "SLEEPY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SLEEPY_GOOSE);
                    case "SWIMMING_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SWIMMING_GOOSE);
                    default -> user.setProfileAvatar(ProfileAvatar.GOOSE_TOKEN_BLUE);
                }
                user.setNumberOfLoginAttempts(((Long) resp.get("numberOfLoginAttempts")).intValue());

                ArrayList<String> historyList = (ArrayList<String>) resp.get("history");
                for (String game : historyList) {
                    String[] historySplit = game.split("|");

                    GameData.GameResult gameResult = null;

                    switch (historySplit[1]) {
                        case "W"-> gameResult = GameData.GameResult.WIN;
                        case "L"-> gameResult = GameData.GameResult.DEFEAT;
                        case "D" -> gameResult = GameData.GameResult.DRAW;
                    }

                    GameData gameData = new GameData(gameResult, historySplit[0], Integer.parseInt(historySplit[2]),
                            historySplit[3]);

                    user.setGameHistory(gameData);
                }

                ArrayList<String> friendsList = (ArrayList<String>) resp.get("friends");
                for (String friendID : friendsList) {
                    user.addFriend(friendID);
                }

                ArrayList<String> pendingFriendsList = (ArrayList<String>) resp.get("pendingFriendRequests");
                for (String friendID : pendingFriendsList) {
                    user.addFriendRequest(friendID);
                }

                return user;

            } else {
                System.out.println("That user does not exist!");
                return null;
            }
        } catch (Exception e) {
            System.out.println("readUserFromDBWithUsername " + e);
            return null;
        }

    }

    /**
     * Returns an ArrayList of all users in the database.
     *
     * @return The ArrayList with User objects, contains all users in DB
     * */
    public static ArrayList<User> readAllUsersFromDB() {
        try {
            db = initDB();
            ArrayList<User> listToReturn = new ArrayList<>();

            ApiFuture<QuerySnapshot> future = db.collection(DB_NAME).get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                Map<String, Object> resp = doc.getData();
                String userID = doc.getId();

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        userID);


                user.setAccountLockedStatus((boolean)resp.get("locked_out"));
                user.setElo(MatchManager.GameType.CHESS, ((Long) resp.get("CHE_elo")).intValue());
                user.setElo(MatchManager.GameType.CONNECT4, ((Long) resp.get("CT4_elo")).intValue());
                user.setElo(MatchManager.GameType.TIC_TAC_TOE, ((Long) resp.get("TTT_elo")).intValue());
                user.setLoginStatus((boolean)resp.get("isLoggedin"));
                switch ((String)resp.get("currentAvatar")){
                    case "GOOSE_KNIFE" -> user.setProfileAvatar(ProfileAvatar.GOOSE_KNIFE);
                    case "GOOSE_GLASSES" -> user.setProfileAvatar(ProfileAvatar.GOOSE_GLASSES);
                    case "BLUSHY" -> user.setProfileAvatar(ProfileAvatar.BLUSHY);
                    case "BENT_NECK_GOOSE_BLUSH" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE_BLUSH);
                    case "BENT_NECK_GOOSE" -> user.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);
                    case "ANGWY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.ANGWY_GOOSE);
                    case "GOTH_GOOSE"-> user.setProfileAvatar(ProfileAvatar.GOTH_GOOSE);
                    case "MUSTACHE_GOOSE"-> user.setProfileAvatar(ProfileAvatar.MUSTACHE_GOOSE);
                    case "SLEEPY_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SLEEPY_GOOSE);
                    case "SWIMMING_GOOSE"-> user.setProfileAvatar(ProfileAvatar.SWIMMING_GOOSE);
                    default -> user.setProfileAvatar(ProfileAvatar.GOOSE_TOKEN_BLUE);
                }
                user.setNumberOfLoginAttempts(((Long) resp.get("numberOfLoginAttempts")).intValue());

                ArrayList<String> historyList = (ArrayList<String>) resp.get("history");
                if (historyList != null) {
                    for (String game : historyList) {
                        String[] historySplit = game.split("\\|");
                        GameData.GameResult gameResult = switch (historySplit[1]) {
                            case "W" -> GameData.GameResult.WIN;
                            case "L" -> GameData.GameResult.DEFEAT;
                            case "D" -> GameData.GameResult.DRAW;
                            default -> null;
                        };
                        GameData gameData = new GameData(gameResult, historySplit[0], Integer.parseInt(historySplit[2]),
                                historySplit[3]);
                        user.setGameHistory(gameData);
                    }
                }

                ArrayList<String> friendsList = (ArrayList<String>) resp.get("friends");
                if (friendsList != null) {
                    for (String friendID : friendsList) {
                        user.addFriend(friendID);
                    }
                }

                ArrayList<String> pendingFriendsList = (ArrayList<String>) resp.get("pendingFriendRequests");
                if (pendingFriendsList != null) {
                    for (String friendID : pendingFriendsList) {
                        user.addFriendRequest(friendID);
                    }
                }

                listToReturn.add(user);
            }

            return listToReturn;

        } catch (Exception e) {
            System.out.println("readAllUsersFromDB " + e);
            return null;
        }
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
        try {
            db = initDB();

            // Create a Map to store the data we want to set
            Map<String, Object> docData = new HashMap<>();
            docData.put("user_name", user.getUsername());
            docData.put("email", user.getEmail());
            docData.put("password", user.getPassword());
            docData.put("locked_out", user.getAccountLockedStatus());
            docData.put("CHE_elo", user.getElo(MatchManager.GameType.CHESS));
            docData.put("CT4_elo", user.getElo(MatchManager.GameType.CONNECT4));
            docData.put("TTT_elo", user.getElo(MatchManager.GameType.TIC_TAC_TOE));
            docData.put("isLoggedin", user.getLoginStatus());
            docData.put("currentAvatar", user.getCurrentAvatar());
            docData.put("numberOfLoginAttempts", user.getNumberOfLoginAttempts());

            ArrayList<String> gameStringArr = new ArrayList<>();

            for (int i = 0; i < user.getGameHistory().size(); i++) {
                GameData gameDataObj = user.getGameHistory().get(i);
                String strToAdd = "";
                switch (gameDataObj.getGameResult()){
                    case WIN ->  strToAdd = gameDataObj.getGameID() + "|W|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                    case DEFEAT -> strToAdd = gameDataObj.getGameID() + "|L|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                    case DRAW -> strToAdd = gameDataObj.getGameID() + "|D|" +
                            Integer.toString(gameDataObj.getChangeInElo()) + "|" + gameDataObj.getOpponentID();
                }

                gameStringArr.add(strToAdd);

            }

            docData.put("history", gameStringArr);
            docData.put("friends", user.getFriendsList());
            docData.put("pendingFriendRequests", user.getFriendRequests());

            // Overwrites existing document (asynchronously) in collection "user" with userID
            ApiFuture<WriteResult> future = db.collection(DB_NAME).document(user.getUserID()).set(docData);

            System.out.println("Update time : " + future.get().getUpdateTime());

            return true;

        } catch (Exception e) {
            System.out.println("addUserToDB " + e);
            return false;
        }

    }
}