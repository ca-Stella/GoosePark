package project.data.authentication;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.NotLoggedInException;
import project.data.authentication.exceptions.UserDoesNotExistException;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in FriendsListManager perform as expected
 *
 * @author Jason Duong
 */

public class TestFriendsListManager {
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
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestNotLoggedIn() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            assert false;//If exception was not caught after calling method
        } catch (NotLoggedInException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestNotLoggedIn() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount__");
        validUser2 = LogInUser.login(validUser2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            validUser.logOut();
            validUser2.logOut();
            FriendsListManager.rejectFriendRequest(validUser, validUser2);
            assert false;//If exception was not caught after calling method
        } catch (NotLoggedInException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestNotLoggedIn() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount__");
        validUser2 = LogInUser.login(validUser2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            validUser.logOut();
            validUser2.logOut();
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            assert false;//If exception was not caught after calling method
        } catch (NotLoggedInException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendNotLoggedIn() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount__");
        validUser2 = LogInUser.login(validUser2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            validUser.logOut();
            validUser2.logOut();
            FriendsListManager.deleteFriend(validUser, validUser2);
            assert false;//If exception was not caught after calling method
        } catch (NotLoggedInException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestInvalidUser1() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount__");

        try{
            FriendsListManager.sendFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount__");

        try{
            FriendsListManager.sendFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly sends a friend request to a user
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount+_+_");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        validUser2 = LogInUser.login(validUser2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            ArrayList<String> friendRequests = validUser.getFriendRequests();
            assertEquals(validUser2.getUserID(), friendRequests.get(friendRequests.size() - 1));//Asserts that the most recent friend request of bob is gibby
        } catch (RuntimeException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestInvalidUser1() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","y_a_hoosecureaccount");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "y_a_hoosecureaccount");

        try{
            FriendsListManager.rejectFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount<>");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount<>");

        try{
            FriendsListManager.rejectFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a CannotUpdateUserInformation
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestInvalidUser3() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount{}{}");
        User invalidUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","AHHHH{H{H{{H{H{}H{}{}");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount{}{}");

        try{
            FriendsListManager.rejectFriendRequest(validUser, invalidUser);//No friend request was sent. No friend request can be declined
            assert false;//If exception was not caught after calling method
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly removes a friend request from a user
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca",";;FE;WFEW;FE");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","E.ETHRJTOIHJ");

        validUser = LogInUser.login(validUser.getEmail(), ";;FE;WFEW;FE");
        validUser2 = LogInUser.login(validUser2.getEmail(), "E.ETHRJTOIHJ");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.rejectFriendRequest(validUser, validUser2);
            assertFalse(validUser.getFriendRequests().contains(validUser2.getUserID()));//Asserts that the bob's list of friend requests no longer has gibby in it
        } catch (RuntimeException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendInvalidUser1() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","WPOGORORPOPO][][][]][[][][][][]][][[][[];]LL[P");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "WPOGORORPOPO][][][]][[][][][][]][][[][[];]LL[P");

        try{
            FriendsListManager.deleteFriend(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendInvalidUser2() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","3/26/2000 is timmys birthday wish him a happy birthday okay dont forget");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "3/26/2000 is timmys birthday wish him a happy birthday okay dont forget");

        try{
            FriendsListManager.deleteFriend(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendInvalidUser3() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount:)");
        User invalidUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount:(");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount:)");

        try{
            FriendsListManager.deleteFriend(validUser, invalidUser);//Not even friends to begin with. Cannot delete them from friend's list
            assert false;//If exception was not caught after calling method
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly removes a friend from a user
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendValidInput() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","++++++");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","-------");

        validUser = LogInUser.login(validUser.getEmail(), "++++++");
        validUser2 = LogInUser.login(validUser2.getEmail(), "-------");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            FriendsListManager.deleteFriend(validUser, validUser2);
            assertFalse(validUser.getFriendsList().contains(validUser2.getUserID()));//Asserts that the bob's list of friends no longer has gibby in it
        } catch (RuntimeException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestInvalidUser1() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccoun|t");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccoun|t");

        try{
            FriendsListManager.acceptFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","\\pppp||||///");
        User invalidUser = null;

        validUser = LogInUser.login(validUser.getEmail(), "\\pppp||||///");

        try{
            FriendsListManager.acceptFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a CannotUpdateUserInformationException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestInvalidUser3() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount!!!!!!!!!!");
        User invalidUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount!!!");

        validUser = LogInUser.login(validUser.getEmail(), "yahoosecureaccount!!!!!!!!!!");

        try{
            FriendsListManager.acceptFriendRequest(validUser, invalidUser);//No friend request was sent. No friend request can be accepted
            assert false;//If exception was not caught after calling method
        } catch (CannotUpdateUserInformationException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        } catch (RuntimeException e){
            assert false;//No other exception expected to catch
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly adds a friend from a user's friend requests
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","gibby is my vest friend");
        User validUser2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","i hate bob");

        validUser = LogInUser.login(validUser.getEmail(), "gibby is my vest friend");
        validUser2 = LogInUser.login(validUser2.getEmail(), "i hate bob");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            assertTrue(validUser.getFriendsList().contains(validUser2.getUserID()));//Asserts that the bob's list of friends has gibby in it
        } catch (RuntimeException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }
}
