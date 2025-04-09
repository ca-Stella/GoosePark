package project.data.authentication;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.*;
import project.data.matchmaking.MatchManager;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in UserInformationManager perform as expected
 *
 * @author Jason Duong
 */

public class TestUserInformationManager {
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
     * Tests if UserInformationManager.changeUsername() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameNotLoggedIn() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try{
            UserInformationManager.changeUsername(newUser, "BOB_THE_BEST");
            assertEquals("BOB_THE_BEST", newUser.getUsername());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws an InvalidUsernameException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameTooShort() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(newUser, "bo");
            assert false;//Expecting exception to be thrown
        } catch (InvalidUsernameException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws an InvalidPasswordException
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordTooShort() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changePassword(newUser, "b+");
            assert false;//Expecting exception to be thrown
        } catch (InvalidPasswordException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryEloReducedTooMuch1() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "TTT0", -12314, opponentUser.getUserID()));
            assert false;//Expecting exception to be thrown
        } catch (CannotUpdateUserInformationException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryEloReducedTooMuch2() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "CHS0", -12314, opponentUser.getUserID()));
            assert false;//Expecting exception to be thrown
        } catch (CannotUpdateUserInformationException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryEloReducedTooMuch3() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "CT40", -12314, opponentUser.getUserID()));
            assert false;//Expecting exception to be thrown
        } catch (CannotUpdateUserInformationException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryOpponentDoesNotExist() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "CT40", -100, "abc123silly"));
            assert false;//Expecting exception to be thrown
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryIllegalEloChange1() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "CT40", 100, opponentUser.getUserID()));
            assert false;//Expecting exception to be thrown
        } catch (CannotUpdateUserInformationException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryIllegalEloChange2() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.WIN, "CT40", -10, opponentUser.getUserID()));
            assert false;//Expecting exception to be thrown
        } catch (CannotUpdateUserInformationException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws an InvalidUsernameException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameTooLong() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(newUser, "BOB_THE_BESTTTTTTTTTTTTTTTTTTTTTTTT");
            assert false;//Expecting exception to be thrown
        } catch (InvalidUsernameException e){
            assert true;//Expected exception is thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws a UsernameIsInDatabaseException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameTakenUsername() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        String reallyCoolUsername = ("" + System.currentTimeMillis()).substring(1,13);
        User otherUser = RegisterUser.registerAccount(reallyCoolUsername,System.currentTimeMillis() + "bobsssemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(newUser, reallyCoolUsername);
            assert false;//Expecting an error to be thrown
        } catch (UsernameIsInDatabaseException e){
            assert true;//Expecting this exception to be thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly throws an EmailIsTakenException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameTakenEmail() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        User otherUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsssemail@gmail.com", "b0b+++");

        newUser = LogInUser.login(newUser.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeEmail(newUser, otherUser.getEmail());
            assert false;//Expecting an error to be thrown
        } catch (EmailIsTakenException e){
            assert true;//Expecting this exception to be thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws a InvalidUsernameException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameIncorrectInfo() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b  0 b");

        newUser = LogInUser.login(newUser.getEmail(), "b  0 b");

        try{
            UserInformationManager.changeUsername(newUser, "bob :]");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (InvalidUsernameException e){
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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b++-");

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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0ba-0wd+");

        newUser = LogInUser.login(newUser.getEmail(), "b0ba-0wd+");

        try{
            UserInformationManager.changeEmail(newUser, "comments@whitehouse.gov");
            assertEquals("comments@whitehouse.gov", newUser.getEmail());
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly throws an InvalidEmailException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEmailIncorrectInfo() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b           ");

        newUser = LogInUser.login(newUser.getEmail(), "b0b           ");

        try{
            UserInformationManager.changeEmail(newUser, "SUPER VALID EMAIL YES AT EMAIL.COM");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (InvalidEmailException e){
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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b             ");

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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :()");

        newUser = LogInUser.login(newUser.getEmail(), "b0b :()");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi :O");
            assertTrue(PasswordUtility.verifyPassword("qwertyboi :O", newUser.getPassword()));
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changePassword() correctly throws an InvalidPasswordException
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordIncorrectInfo() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :()");

        newUser = LogInUser.login(newUser.getEmail(), "b0b :()");

        try{
            UserInformationManager.changePassword(newUser, "qwertyboi");
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (InvalidPasswordException e){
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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b ++++++++");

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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :O");

        newUser = LogInUser.login(newUser.getEmail(), "b0b :O");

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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :(");

        newUser = LogInUser.login(newUser.getEmail(), "b0b :(");

        try{
            UserInformationManager.changeElo(newUser, -9, MatchManager.GameType.CHESS);//Elo is too realistically small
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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :sobs:");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "TTT0", 200, opponentUser.getUserID());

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
     * Tests if UserInformationManager.changeGameHistory() correctly changes the game history of a user
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryLoggedIn() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        newUser = LogInUser.login(newUser.getEmail(), "b0b<----");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "TTT0", -200, opponentUser.getUserID());

        try{
            UserInformationManager.changeGameHistory(newUser, properData);
            ArrayList<GameData> gameHistory = newUser.getGameHistory();
            assertEquals(properData, gameHistory.get(gameHistory.size() - 1));//Asserts that the game history was successfully changed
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
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b000+");
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        newUser = LogInUser.login(newUser.getEmail(), "b0b000+");

        try{
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DRAW, "not valid game ID", 200, opponentUser.getUserID()));
            assert false;//Intentionally will cause the test to fail (method is expected to throw an exception)
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally will cause the test to pass
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw any other exceptions)
        }
    }

    /**
     * Tests if UserInformationManager.changeUsername() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameUserDoesNotExistException() {
        User newUser = null;

        try {
            UserInformationManager.changeUsername(newUser, "weeoo");
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeEmail() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEmailUserDoesNotExistException() {
        User newUser = null;

        try {
            UserInformationManager.changeEmail(newUser, "weeoo@gmail.com");
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changePassword() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changePasswordUserDoesNotExistException() {
        User newUser = null;

        try {
            UserInformationManager.changePassword(newUser, "aoiejg123++++");
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeElo() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeEloUserDoesNotExistException() {
        User newUser = null;

        try {
            UserInformationManager.changeElo(newUser, 293, MatchManager.GameType.CHESS);
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeAvatar() correctly changes the user's avatar
     *
     * @author Jason Duong
     */
    @Test
    public void changeAvatarLoggedIn() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");

        newUser = LogInUser.login(newUser.getEmail(), "b0b<----");

        try {
            UserInformationManager.changeAvatar(newUser, ProfileAvatar.GOOSE_KNIFE);
            assertEquals(newUser.getCurrentAvatar(), ProfileAvatar.GOOSE_KNIFE);//Asserts that the user's avatar was successfully changed
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeAvatar() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeAvatarNotLoggedIn() {
        User newUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");

        try {
            UserInformationManager.changeAvatar(newUser, ProfileAvatar.GOOSE_KNIFE);
            assert false;//Expected to throw an exception
        } catch (NotLoggedInException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeAvatar() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeAvatarUserDoesNotExistException() {
        User newUser = null;

        try {
            UserInformationManager.changeAvatar(newUser, ProfileAvatar.GOOSE_KNIFE);
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryUserDoesNotExistException() {
        User newUser = null;
        User opponentUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        try {
            UserInformationManager.changeGameHistory(newUser, new GameData(GameData.GameResult.DEFEAT, "TTT0", -100, opponentUser.getUserID()));
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }
}