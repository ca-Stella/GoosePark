package project.data.authentication;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.UserDoesNotExistException;
import project.data.matchmaking.MatchManager;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in Database perform as expected
 *
 * @author Maria Valdes
 */

public class TestDatabase {
    /**
     * Tests add user functionality, expected to return true if successful
     *
     * @author Maria Valdes
     */
    @Test
    public void addUserToDBTest() {
        String uID = Database.generateUserID();

        User newUser = new User(("testUser" + System.currentTimeMillis()).substring(1,5), System.currentTimeMillis() + "test@gmail.com", "password", uID);
        boolean test = Database.addUserToDB(newUser);

        Database.deleteUserFromDB(newUser.getUserID());

        assertEquals(true, test);
    }

    /**
     * Tests if updateUserInfoDB updates the user info correctly, checks against the current instance of the user and the
     * user returned by the database.
     *
     * @author Maria Valdes
     */
    @Test
    public void testUpdateUser() {
        String uID = Database.generateUserID();

        User newUser = new User(("testUser" + System.currentTimeMillis()).substring(1,5), System.currentTimeMillis() + "bob2semail@gmail.com", "b0b____", uID);
        Database.addUserToDB(newUser);

        newUser.setLoginStatus(true);
        newUser.setElo(MatchManager.GameType.CHESS, 2000);
        newUser.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);

        newUser.setGameHistory(new GameData(GameData.GameResult.WIN,"CHS002", 27, "AfEWhAQGlmWogmi0zPRp"));

        Database.updateUserInfoDB(newUser);

        User userFromDB = Database.readUserFromDBWithUID(newUser.getUserID());

        Database.deleteUserFromDB(newUser.getUserID());

        assertEquals(newUser, userFromDB);
    }

    /**
     * Tests read user with UID functionality
     *
     * @author Maria Valdes
     */
    @Test
    public void readUserFromDBWithUIDTest() {
        String uID = Database.generateUserID();

        User newUser = new User(("testUser" + System.currentTimeMillis()).substring(1,5), System.currentTimeMillis() + "test@gmail.com", "password", uID);
        Database.addUserToDB(newUser);

        User testUser = Database.readUserFromDBWithUID(uID);

        Database.deleteUserFromDB(newUser.getUserID());

        assertEquals(newUser, testUser);
    }

    /**
     * Tests read user with email functionality
     *
     * @author Maria Valdes
     */
    @Test
    public void readUserFromDBWithEmailTest() {
        String uID = Database.generateUserID();

        User newUser = new User(("testUser" + System.currentTimeMillis()).substring(1,5), System.currentTimeMillis() + "test@gmail.com", "password", uID);
        Database.addUserToDB(newUser);

        User testUser = Database.readUserFromDBWithEmail(newUser.getEmail());

        Database.deleteUserFromDB(newUser.getUserID());

        assertEquals(newUser, testUser);
    }

    /**
     * Tests read user with email functionality
     *
     * @author Maria Valdes
     */
    @Test
    public void readUserFromDBWithUsernameTest() {
        String uID = Database.generateUserID();

        User newUser = new User(("testUser" + System.currentTimeMillis()).substring(1,5), System.currentTimeMillis() + "test@gmail.com", "password", uID);
        Database.addUserToDB(newUser);

        User testUser = Database.readUserFromDBWithUsername(newUser.getUsername());

        Database.deleteUserFromDB(newUser.getUserID());

        assertEquals(newUser, testUser);
    }

//    /**
//     * Deletes a user in the DB, must have exact reference to user. Really only used if backend is not available
//     *
//     * @author Maria Valdes
//     */
//    @Disabled
//    @Test
//    public void deleteAUsersFromDBTest() {
//        String test = Database.deleteUserFromDB("4d5JKXgPHI7QOIBuPsr8");
//
//        assertEquals("4d5JKXgPHI7QOIBuPsr8", test);
//    }
}
