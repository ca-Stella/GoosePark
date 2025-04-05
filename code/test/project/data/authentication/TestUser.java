package project.data.authentication;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods for User that have not already tested in other files perform as expected
 *
 * @author Jason Duong
 */

public class TestUser {
    /**
     * Clears the database after each unit test
     *
     * @author Jason Duong
     */
    @AfterEach
    public void clearDatabase() {
        assertTrue(Database.testingOnly_deleteAllUsersFromDB());
    }

    /**
     * Tests if User.equals() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void testEquals1() {
        User user = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        assertFalse(user.equals(null));
    }

    /**
     * Tests if User.equals() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void testEquals2() {
        User user = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        User user2 = RegisterUser.registerAccount("kpop_!!!!!!", "I_LOVE_KPOP2@gmail.com", "insert famous k-pop person's name here");

        assertFalse(user.equals(user2));
    }


    /**
     * Tests if User.logOut() correctly logs the user out
     *
     * @author Jason Duong
     */
    @Test
    public void testLogOut() {
        User user = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        User returnedUser = LogInUser.login("I_LOVE_KPOP@gmail.com","insert famous k-pop person's name here");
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

        try{
            LogInUser.login(user.getEmail(), "");
        } catch (RuntimeException e){
            try{
                LogInUser.login(user.getEmail(), "");
            } catch (RuntimeException a){
                //do nothing
            }
        }

        assertEquals(2, user.getNumberOfLoginAttempts());
    }

    /**
     * Tests if User.getWinCount() correctly returns the user's win count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetWinCount() {
        User user = RegisterUser.registerAccount("hethe", "wawd@wawd.wawdd", "aowijfosijef+++++++++");
        User opponent = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjgoijseg.com", "aoijeg+_{{:FLE");

        user = LogInUser.login(user.getEmail(), "aowijfosijef+++++++++");

        //--Add wins to user--
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.WIN, "TTT0", 100, opponent.getUserID()));
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.WIN, "TTT1", 100, opponent.getUserID()));
        //--------------------

        assertEquals(2, user.getWinCount());//Asserts that the number of wins is equal to the number of wins added to the user
    }

    /**
     * Tests if User.getLossCount() correctly returns the user's loss count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetLossCount() {
        User user = RegisterUser.registerAccount("hethe", "wawd@wddd.wddd", "aowijfosijef+++++++++");
        User opponent = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjg.oijseg.com", "aoijeg+_{{:FLE");

        user = LogInUser.login(user.getEmail(), "aowijfosijef+++++++++");

        //--Add losses to user--
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.DEFEAT, "TTT0", -1, opponent.getUserID()));
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.DEFEAT, "TTT1", -1, opponent.getUserID()));
        //----------------------

        assertEquals(2, user.getLossCount());//Asserts that the number of losses is equal to the number of losses added to the user
    }

    /**
     * Tests if User.getDrawCount() correctly returns the user's win count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetDrawCount() {
        User user = RegisterUser.registerAccount("hethe", "wooo@woo.wawd", "aowijfosijef+++++++++");
        User opponent = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjgoijseg.com", "aoijeg+_{{:FLE");

        user = LogInUser.login(user.getEmail(), "aowijfosijef+++++++++");

        //--Add draws to user--
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.DRAW, "TTT0", 100, opponent.getUserID()));
        UserInformationManager.changeGameHistory(user, new GameData(GameData.GameResult.DRAW, "TTT1", 100, opponent.getUserID()));
        //---------------------

        assertEquals(2, user.getDrawCount());//Asserts that the number of draws is equal to the number of draws added to the user
    }
}
