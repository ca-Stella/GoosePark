package project.data.authentication;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.AccountLockedException;
import project.data.authentication.exceptions.InvalidEmailException;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Contains tests designed to check if methods in LogInUser perform as expected
 *
 * @author Jason Duong
 */

public class TestLogInUser {

    User user1 = null;
    User user2 = null;

    /**
     * Removes the test users added after each unit test
     *
     * @author Jason Duong
     */
    @AfterEach
    public void clearUser() {
        if (user1 != null){//If user1 has been added to the DB
            Database.deleteUserFromDB(user1.getUserID());//Deletes one of the newly added test users
            user1 = null;
        }
        if (user2 != null){//If user2 has been added to the DB
            Database.deleteUserFromDB(user2.getUserID());//Deletes one of the other newly added test users
            user2 = null;
        }
    }

    /**
     * Tests if LogInUser.login() correctly throws an AccountLockedException and locks the user's account
     *
     * @author Jason Duong
     */
    @Test
    public void loginMaxedLoginAttempts() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13), System.currentTimeMillis() + "bobsemail@gmail.com", "b0b____");
        RuntimeException exceptionThrown = null;
        int maxedNumberOfLoginAttempts = 5;

        for (int i = 0; i <= maxedNumberOfLoginAttempts; i++){//For loop that'll loop the expected number of times until the user should be locked out (6 times, 5 to lock the user, 1 more time to throw locked exception)
            try{
                LogInUser.login(user1.getEmail(), "notb0b");
            } catch (AccountLockedException e) {
                exceptionThrown = e;
            } catch (RuntimeException e){
                exceptionThrown = e;
            }
        }

        if (exceptionThrown instanceof AccountLockedException){
            assertTrue(Database.readUserFromDBWithEmail(user1.getEmail()).getAccountLockedStatus());//Checks if the account is correctly locked
        } else{
            assert false;
        }
    }

    /**
     * Tests if LogInUser.login() correctly logs the user in
     *
     * @author Jason Duong
     */
    @Test
    public void testCorrectLogin() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13), System.currentTimeMillis() + "bobsemail@gmail.com", "b0b____");

        try{
            User loggedInUser = LogInUser.login(user1.getEmail(), "b0b____");

            if (!loggedInUser.getLoginStatus()){//User is not logged in
                assert false;//Intentionally will cause the test to fail (user must be logged in)
            }

            assertTrue(loggedInUser.equals(user1));//Asserts that these two objects are equal (should be)
        } catch (RuntimeException e){
            assert false;//Intentionally will cause the test to fail (not expected to throw any exceptions)
        }
    }

    /**
     * Tests if LogInUser.login() correctly throws an InvalidEmailException
     *
     * @author Jason Duong
     */
    @Test
    public void testInvalidEmailException() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13), System.currentTimeMillis() + "bobsemail@gmail.com", "b0b____");

        try {
            LogInUser.login("", "b0b____");
            assert false;//Expecting to throw an error
        } catch (InvalidEmailException e){
            assert true;//Expected exception was thrown
        } catch (RuntimeException e){
            assert false;//Intentionally will cause the test to fail (not expected to throw any exceptions)
        }
    }
}