package project.data.authentication;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.UserDoesNotExistException;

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
