package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.AccountLockedException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in LogInUserSession perform as expected
 *
 * @author Jason Duong
 */

public class TestLogInUserSession {
    /**
     * Tests if LogInUserSession.login() correctly throws an AccountLockedException and locks the user's account
     *
     * @author Jason Duong
     */
    @Test
    public void loginMaxedLoginAttempts() {
        User newUser = RegisterUser.registerAccount("bob!#@", "bobsemail@gmail.com", "b0b____");

        int maxedNumberOfLoginAttempts = 5;

//        LogInUserSession session = new LogInUserSession();

        try{
            for (int i = 0; i < maxedNumberOfLoginAttempts; i++){//For loop that'll loop the expected number of times until the user should be locked out
//                session.login("bobsemail@gmail.com", "notb0b");
            }
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (AccountLockedException e){
            assertTrue(newUser.getAccountLockedStatus());//Checks if the account is correctly locked
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if LogInUserSession.login() correctly returns null (to show that login failed)
     *
     * @author Jason Duong
     */
    @Test
    public void loginIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bobjoe", "bobsemail@gmail.com", "b0b+_+_");

//        LogInUserSession session = new LogInUserSession();

        try{
//            User result = session.login("bobsemail@gmail.com", "notb0b");
//            assertNull(result);
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any exceptions)
        }
    }

    /**
     * Tests if LogInUserSession.login() correctly returns the user based on login details (to show that login was successful)
     *
     * @author Jason Duong
     */
    @Test
    public void loginCorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob~<3", "bobsemail@gmail.com", "i hate you gibby");

//        LogInUserSession session = new LogInUserSession();

        try{
//            User result = session.login("bobsemail@gmail.com", "i hate you gibby");

            if (!newUser.getLoginStatus()){
                assert false;//Intentionally will cause the test to fail (user must be logged in)
            }

//            assertEquals(newUser.getEmail(), result.getEmail());//Asserts that the user returned after a successful login is the user we're expecting
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any exceptions)
        }
    }
}