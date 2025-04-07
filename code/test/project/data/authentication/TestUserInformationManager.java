package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.NotLoggedInException;
import project.data.matchmaking.MatchManager;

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
        User newUser = RegisterUser.registerAccount("bob++", "bobsemail@gmail.com", "b0b+++");

        try{
            UserInformationManager.changeUsername(newUser, "BOB_THE_BEST");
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
        User newUser = RegisterUser.registerAccount("bob_=-", "bobsemail@gmail.com", "b0b+++");

        try{
            UserInformationManager.changeUsername(newUser, "BOB_THE_BEST");
            assertEquals("BOB_THE_BEST", newUser.getUsername());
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
        User newUser = RegisterUser.registerAccount("bob:]]", "bobsemail@gmail.com", "b  0 b");

        try{
            UserInformationManager.changeUsername(newUser, "bob :]");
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
        User newUser = RegisterUser.registerAccount("bobawd", "bobsemail@gmail.com", "b0b++-");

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
        User newUser = RegisterUser.registerAccount("bob-0f", "bobsemail@gmail.com", "b0ba-0wd+");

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
        User newUser = RegisterUser.registerAccount("bob{}->", "bobsemail@gmail.com", "b0b           ");

        try{
            UserInformationManager.changeEmail(newUser, "SUPER VALID EMAIL YES AT EMAIL.COM");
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
        User newUser = RegisterUser.registerAccount("bob=)", "bobsemail@gmail.com", "b0b             ");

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
        User newUser = RegisterUser.registerAccount("bob:()", "bobsemail@gmail.com", "b0b :()");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi :O");
            assertEquals("qwertyboi :O", newUser.getPassword());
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
        User newUser = RegisterUser.registerAccount("bob:()", "bobsemail@gmail.com", "b0b :()");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi");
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
        User newUser = RegisterUser.registerAccount("bob:O", "bobsemail@gmail.com", "b0b ++++++++");

        try{
            UserInformationManager.changeElo(newUser, 100, MatchManager.GameType.CHESS);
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
        User newUser = RegisterUser.registerAccount("bob:O", "bobsemail@gmail.com", "b0b :O");

        try{
            UserInformationManager.changeElo(newUser, 999, MatchManager.GameType.CHESS);
            assertEquals(999, newUser.getElo(MatchManager.GameType.CHESS));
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
        User newUser = RegisterUser.registerAccount("bob:)", "bobsemail@gmail.com", "b0b :(");

        try{
            UserInformationManager.changeElo(newUser, 999999999, MatchManager.GameType.CHESS);//Elo is too realistically large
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
        User newUser = RegisterUser.registerAccount("bob:|", "bobsemail@gmail.com", "b0b :sobs:");
        User opponentUser = RegisterUser.registerAccount("joe:C", "billybillysilly@gmail.com", "silly :silly:");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "INSERT_CORRECT_GAME_ID", 200, "id2");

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
        User newUser = RegisterUser.registerAccount("bob->", "bobsemail@gmail.com", "b0b<----");
        User opponentUser = RegisterUser.registerAccount("joe<---", "billybillysilly@gmail.com", "silly_123");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "INSERT_CORRECT_GAME_ID", 200, "id2");

        try{
            UserInformationManager.changeGameHistory(newUser, properData);
            assertEquals(properData, newUser.getGameHistory().get(newUser.getGameHistory().size() - 1));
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
        User opponentUser = RegisterUser.registerAccount("joe<---", "billybillysilly@gmail.com", "silly_123");

        try{
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DRAW, "not valid game ID", 200, "id2"));
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }
}