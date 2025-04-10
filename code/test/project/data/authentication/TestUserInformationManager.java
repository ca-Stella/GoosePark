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
     * Tests if UserInformationManager.changeUsername() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void changeUsernameNotLoggedIn() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        try{
            UserInformationManager.changeUsername(user1, "BOB_THE_BEST");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try{
            UserInformationManager.changeUsername(user1, "BOB_THE_BEST");
            assertEquals("BOB_THE_BEST", user1.getUsername());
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(user1, "bo");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changePassword(user1, "b+");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "TTT0", -12314, user2.getUserID()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "CHS0", -12314, user2.getUserID()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "CT40", -12314, user2.getUserID()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "CT40", -100, "abc123silly"));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "CT40", 100, user2.getUserID()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.WIN, "CT40", -10, user2.getUserID()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(user1, "BOB_THE_BESTTTTTTTTTTTTTTTTTTTTTTTT");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        String reallyCoolUsername = ("" + System.currentTimeMillis()).substring(1,13);
        user2 = RegisterUser.registerAccount(reallyCoolUsername,System.currentTimeMillis() + "bobsssemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeUsername(user1, reallyCoolUsername);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b+++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsssemail@gmail.com", "b0b+++");

        user1 = LogInUser.login(user1.getEmail(), "b0b+++");

        try {
            UserInformationManager.changeEmail(user1, user2.getEmail());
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b  0 b");

        user1 = LogInUser.login(user1.getEmail(), "b  0 b");

        try{
            UserInformationManager.changeUsername(user1, "bob :]");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b++-");

        try{
            UserInformationManager.changeEmail(user1, "comments@whitehouse.gov");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0ba-0wd+");

        user1 = LogInUser.login(user1.getEmail(), "b0ba-0wd+");

        try{
            UserInformationManager.changeEmail(user1, "comments@whitehouse.gov");
            assertEquals("comments@whitehouse.gov", user1.getEmail());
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b           ");

        user1 = LogInUser.login(user1.getEmail(), "b0b           ");

        try{
            UserInformationManager.changeEmail(user1, "SUPER VALID EMAIL YES AT EMAIL.COM");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b             ");

        try{
            UserInformationManager.changePassword(user1, "qwertyboi");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :()");

        user1 = LogInUser.login(user1.getEmail(), "b0b :()");

        try{
            UserInformationManager.changePassword(user1, "qwertyboi :O");
            assertTrue(PasswordUtility.verifyPassword("qwertyboi :O", user1.getPassword()));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :()");

        user1 = LogInUser.login(user1.getEmail(), "b0b :()");

        try{
            UserInformationManager.changePassword(user1, "qwertyboi");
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b ++++++++");

        try{
            UserInformationManager.changeElo(user1, 100, MatchManager.GameType.CHESS);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :O");

        user1 = LogInUser.login(user1.getEmail(), "b0b :O");

        try{
            UserInformationManager.changeElo(user1, 999, MatchManager.GameType.CHESS);
            assertEquals(999, user1.getElo(MatchManager.GameType.CHESS));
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :(");

        user1 = LogInUser.login(user1.getEmail(), "b0b :(");

        try{
            UserInformationManager.changeElo(user1, -9, MatchManager.GameType.CHESS);//Elo is too realistically small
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b :sobs:");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly :silly:");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "TTT0", 200, user2.getUserID());

        try{
            UserInformationManager.changeGameHistory(user1, properData);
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
    /*
    @Test
    public void changeGameHistoryLoggedIn() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        user1 = LogInUser.login(user1.getEmail(), "b0b<----");

        GameData properData = new GameData(GameData.GameResult.DEFEAT, "TTT0", -200, user2.getUserID());

        try{
            UserInformationManager.changeGameHistory(newUser, properData);
            ArrayList<GameData> gameHistory = newUser.getGameHistory();
            assertEquals(properData, gameHistory.get(gameHistory.size() - 1));//Asserts that the game history was successfully changed
            UserInformationManager.changeGameHistory(user1, properData);
            assertEquals(properData, user1.getGameHistory().get(user1.getGameHistory().size()-1));
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }

     */

    /**
     * Tests if UserInformationManager.changeGameHistory() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void changeGameHistoryIncorrectInfo() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b000+");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        user1 = LogInUser.login(user1.getEmail(), "b0b000+");

        try{
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DRAW, "not valid game ID", 200, user2.getUserID()));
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
        user1 = null;

        try {
            UserInformationManager.changeUsername(user1, "weeoo");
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
        user1 = null;

        try {
            UserInformationManager.changeEmail(user1, "weeoo@gmail.com");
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
        user1 = null;

        try {
            UserInformationManager.changePassword(user1, "aoiejg123++++");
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
        user1 = null;

        try {
            UserInformationManager.changeElo(user1, 293, MatchManager.GameType.CHESS);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");

        user1 = LogInUser.login(user1.getEmail(), "b0b<----");

        try {
            UserInformationManager.changeAvatar(user1, ProfileAvatar.GOOSE_KNIFE);
            assertEquals(user1.getCurrentAvatar(), ProfileAvatar.GOOSE_KNIFE);//Asserts that the user's avatar was successfully changed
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "bobsemail@gmail.com", "b0b<----");

        try {
            UserInformationManager.changeAvatar(user1, ProfileAvatar.GOOSE_KNIFE);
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
        user1 = null;

        try {
            UserInformationManager.changeAvatar(user1, ProfileAvatar.GOOSE_KNIFE);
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
        user1 = null;
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybillysilly@gmail.com", "silly_123");

        try {
            UserInformationManager.changeGameHistory(user1, new GameData(GameData.GameResult.DEFEAT, "TTT0", -100, user2.getUserID()));
            assert false;//Expected to throw an exception
        } catch (UserDoesNotExistException e){
            assert true;//Expected exception thrown
        } catch (RuntimeException e) {//Catches general exceptions
            assert false;//Intentionally will cause the test to fail (not expected to throw an exception)
        }
    }
}