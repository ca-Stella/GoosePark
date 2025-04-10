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
     * Tests add user functionality
     *
     * @author Maria Valdes
     */
    @Test
    public void addUserToDBTest() {
        String uID = Database.generateUserID();

        User newUser = new User("bobbbb", "email@yahoo.com", "password", uID);
        boolean test = Database.addUserToDB(newUser);

        assertEquals(true, test);
    }

    /**
     * Tests if updateUserInfoDB updates the user info correctly
     *
     * @author Maria Valdes
     */
    @Test
    public void testUpdateUser() {
        String uID = Database.generateUserID();

        User newUser = new User(("" + System.currentTimeMillis()).substring(1,13), System.currentTimeMillis() + "bob2semail@gmail.com", "b0b____", uID);
        Database.addUserToDB(newUser);

        newUser.setLoginStatus(true);
        newUser.setElo(MatchManager.GameType.CHESS, 2000);
        newUser.setProfileAvatar(ProfileAvatar.BENT_NECK_GOOSE);

        newUser.setGameHistory(new GameData(GameData.GameResult.WIN,"CHS002", 27, "AfEWhAQGlmWogmi0zPRp"));

        Database.updateUserInfoDB(newUser);

        User userFromDB = Database.readUserFromDBWithUID(newUser.getUserID());

        assertEquals(newUser, userFromDB);
    }


//    /**
//     * Deletes all users in the DB
//     *
//     * @author Maria Valdes
//     */
//    @Disabled
//    @Test
//    public void deleteAllUsersFromDBTest() {
//        boolean test = Database.testingOnly_deleteAllUsersFromDB();
//
//        assertEquals(true, test);
//    }
//
//    /**
//     * Deletes a users in the DB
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

    /**
     * Tests read user functionality
     *
     * @author Maria Valdes
     */
    @Test
    public void readUserFromDBWithUIDTest() {
        String uID = Database.generateUserID();

        User newUser = new User("testUser2", "email@yahoo.com", "password", uID);
        Database.addUserToDB(newUser);

        User testUser = Database.readUserFromDBWithUID(uID);

        assertEquals(newUser, testUser);
    }
}
