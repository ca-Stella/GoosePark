package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.NotLoggedInException;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in UserInformationManager perform as expected
 *
 * @author Jason Duong
 */

public class TestUserInformationManager {
    /**
     * Tests if UserInformationManager.changeUsername() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameNotLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeUsername(newUser, "BOB_THE_BEST_PLAYER");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (NotLoggedInException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly changes the username
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeUsername(newUser, "BOB_THE_BEST_PLAYER");
            assertEquals("BOB_THE_BEST_PLAYER", newUser.getUsername());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeUsername(newUser, INSERT_USERNAME_FORMAT_THATLL_FAIL);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEmailNotLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeEmail(newUser, "comments@whitehouse.gov");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (NotLoggedInException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly changes the email
     *
     * @author Jason Duong
     */
    @Test
    public void changeEmailLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeEmail(newUser, "comments@whitehouse.gov");
            assertEquals("comments@whitehouse.gov", newUser.getEmail());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEmailIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeEmail(newUser, INSERT_EMAIL_FORMAT_THATLL_FAIL);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changePassword() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordNotLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (NotLoggedInException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changePassword() correctly changes the password
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi");
            assertEquals("qwertyboi", newUser.getPassword());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changePassword() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changePassword(newUser, INSERT_PASSWORD_FORMAT_THATLL_FAIL);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeElo() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEloNotLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeElo(newUser, 100);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (NotLoggedInException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeElo() correctly changes the elo
     *
     * @author Jason Duong
     */
    @Test
    public void changeEloLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeElo(newUser, 999999999);
            assertEquals(999999999, newUser.getElo());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeElo() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEloIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeElo(newUser, INSERT_ELO_FORMAT_THATLL_FAIL);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryNotLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");
        User opponentUser = RegisterUser.registerAccount("BILLY-BOBBY-JOE", "billybillysilly@gmail.com", "silly");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, INSERT_CORRECT_GAME_ID, INSERT_PROPER_ELO, "BILLY-BOBBY-JOE");

        try{
            UserInformationManager.changeGameHistory(newUser, properData);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (NotLoggedInException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly changes the elo
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryLoggedIn() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");
        User opponentUser = RegisterUser.registerAccount("BILLY-BOBBY-JOE", "billybillysilly@gmail.com", "silly");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, INSERT_CORRECT_GAME_ID, INSERT_PROPER_ELO, "BILLY-BOBBY-JOE");

        try{
            UserInformationManager.changeGameHistory(newUser, properData);
            assertEquals(properData, newUser.getGameHistory().getLast());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryIncorrectInfo() {
        User newUser = RegisterUser.registerAccount("bob", "bobsemail@gmail.com", "b0b");

        try{
            UserInformationManager.changeGameHistory(newUser, INSERT_SOMETHING_INVALID);
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }
}