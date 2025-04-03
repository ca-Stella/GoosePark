package project.data.authentication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods for User that have not already tested in other files perform as expected
 *
 * @author Jason Duong
 */

public class TestUser {


    /**
     * Tests if User.logOut() correctly logs the user out
     *
     * @author Jason Duong
     */
    @Test
    public void testLogOut() {
        User user = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        LogInUser.login("I_LOVE_KPOP@gmail.com","insert famous k-pop person's name here");
        User returnedUser = session.login("I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        returnedUser.logOut();
        assertFalse(user.getLoginStatus());
    }

    /**
     * Tests if User.getNumberOfLoginAttempts() correctly returns the number of login attempts
     *
     * @author Jason Duong
     */
    @Test
    public void testGetLoginAttempts() {
        User user = RegisterUser.registerAccount("emo_man", "emo-man@gmail.com", "123456+");
        LogInUserSession session = new LogInUserSession();
        User returnedUser = session.login("", "");//Fails login
        returnedUser = session.login("", "");//Fails login
        assertEquals(2, user.getNumberOfLoginAttempts());
    }

    /**
     * Tests if User.getWinCount() correctly returns the user's win count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetWinCount() {
        User user = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
        //find some way to inject wins into the user (maybe using another team's add in methods?)
        assertEquals(2, user.getWinCount());
    }

    /**
     * Tests if User.getLossCount() correctly returns the user's loss count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetLossCount() {
        User user = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
        //find some way to inject losses into the user (maybe using another team's add in methods?)
        assertEquals(2, user.getLossCount());
    }
}
