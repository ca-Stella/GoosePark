package project.data.authentication;

import org.junit.jupiter.api.*;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods for User that have not already tested in other files perform as expected
 *
 * @author Jason Duong
 */

public class TestUser {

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

    @Disabled
    static public void eee(){
        User user = Database.readUserFromDBWithEmail("emo-man@gmail.com");
        Database.deleteUserFromDB(user.getUserID());
    }

    @AfterAll
    static public void eeee(){
        ArrayList<User> list = Database.readAllUsersFromDB();
        for (int i = 0; i < list.size(); i++){
            if (list.get(i) == null){
                System.out.println("There is a null user");
            } else{
                System.out.println(list.get(i).getEmail());
            }
        }
    }

    /**
     * Tests if User.equals() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void testEquals1() {
        user1 = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        assertFalse(user1.equals(null));
    }

    /**
     * Tests if User.equals() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void testEquals2() {
        user1 = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        user2 = RegisterUser.registerAccount("kpop_!!!!!!", "I_LOVE_KPOP2@gmail.com", "insert famous k-pop person's name here");

        assertFalse(user1.equals(user2));
    }


    /**
     * Tests if User.logOut() correctly logs the user out
     *
     * @author Jason Duong
     */
    @Test
    public void testLogOut() {
        user1 = RegisterUser.registerAccount("kpop_enjoyer", "I_LOVE_KPOP@gmail.com", "insert famous k-pop person's name here");
        user2 = LogInUser.login("I_LOVE_KPOP@gmail.com","insert famous k-pop person's name here");
        user2.logOut();
        assertFalse(user1.getLoginStatus());
    }

    /**
     * Tests if User.getNumberOfLoginAttempts() correctly returns the number of login attempts
     *
     * @author Jason Duong
     */
    @Test
    public void testGetLoginAttempts() {
        user1 = RegisterUser.registerAccount("emo_man", "emo-man@gmail.com", "123456+");

        try{
            LogInUser.login(user1.getEmail(), "");
        } catch (RuntimeException e){
            try{
                LogInUser.login(user1.getEmail(), "");
            } catch (RuntimeException a){
                //do nothing
            }
        }

        assertEquals(2, Database.readUserFromDBWithEmail(user1.getEmail()).getNumberOfLoginAttempts());
    }

    /**
     * Tests if User.getWinCount() correctly returns the user's win count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetWinCount() {
        user1 = RegisterUser.registerAccount("fhiuiuwef", "wawd@wawd.wawdd", "aowijfosijef+++++++++");
        user2 = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjgoijseg.com", "aoijeg+_{{:FLE");

        user1 = LogInUser.login(user1.getEmail(), "aowijfosijef+++++++++");

        //--Add wins to user--
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.WIN, "TTT0", 100, user2.getUserID()));
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.WIN, "TTT1", 100, user2.getUserID()));
        //--------------------

        assertEquals(2, user1.getWinCount());//Asserts that the number of wins is equal to the number of wins added to the user
    }

    /**
     * Tests if User.getLossCount() correctly returns the user's loss count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetLossCount() {
        user1 = RegisterUser.registerAccount("wfewef", "wawd@wddd.wddd", "aowijfosijef+++++++++");
        user2 = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjg.oijseg.com", "aoijeg+_{{:FLE");

        user1 = LogInUser.login(user1.getEmail(), "aowijfosijef+++++++++");

        //--Add losses to user--
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "TTT0", -1, user2.getUserID()));
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "TTT1", -1, user2.getUserID()));
        //----------------------

        assertEquals(2, user1.getLossCount());//Asserts that the number of losses is equal to the number of losses added to the user
    }

    /**
     * Tests if User.getDrawCount() correctly returns the user's win count
     *
     * @author Jason Duong
     */
    @Test
    public void testGetDrawCount() {
        user1 = RegisterUser.registerAccount("cddcc2", "wooo@woo.wawd", "aowijfosijef+++++++++");
        user2 = RegisterUser.registerAccount("fawfawf", "awodij@aoiwjoaiwjgoijseg.com", "aoijeg+_{{:FLE");

        user1 = LogInUser.login(user1.getEmail(), "aowijfosijef+++++++++");

        //--Add draws to user--
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DRAW, "TTT0", 100, user2.getUserID()));
        UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DRAW, "TTT1", 100, user2.getUserID()));
        //---------------------

        assertEquals(2, user1.getDrawCount());//Asserts that the number of draws is equal to the number of draws added to the user
    }
}
