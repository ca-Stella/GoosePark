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
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a NotLoggedInException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestNotLoggedIn() {
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount__");
        user2 = LogInUser.login(user2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            user1.logOut();
            user2.logOut();
            FriendsListManager.rejectFriendRequest(user1, user2);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount__");
        user2 = LogInUser.login(user2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            user1.logOut();
            user2.logOut();
            FriendsListManager.acceptFriendRequest(user1, user2);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount__");
        user2 = LogInUser.login(user2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            FriendsListManager.acceptFriendRequest(user1, user2);
            user1.logOut();
            user2.logOut();
            FriendsListManager.deleteFriend(user1, user2);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount__");

        try{
            FriendsListManager.sendFriendRequest(user1, invalidUser);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount__");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount__");

        try{
            FriendsListManager.sendFriendRequest(invalidUser, user1);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount+_+_");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount__+");

        user2 = LogInUser.login(user2.getEmail(), "yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            ArrayList<String> friendRequests = validUser.getFriendRequests();
            assertEquals(validUser2.getUserID(), friendRequests.get(friendRequests.size() - 1));//Asserts that the most recent friend request of bob is gibby
            FriendsListManager.sendFriendRequest(user1, user2);
            assertEquals(user2.getUserID(), user1.getFriendRequests().get(user1.getFriendRequests().size()-1));//Asserts that the most recent friend request of bob is gibby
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","y_a_hoosecureaccount");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "y_a_hoosecureaccount");

        try{
            FriendsListManager.rejectFriendRequest(user1, invalidUser);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount<>");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount<>");

        try{
            FriendsListManager.rejectFriendRequest(invalidUser, user1);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount{}{}");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","AHHHH{H{H{{H{H{}H{}{}");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount{}{}");

        try{
            FriendsListManager.rejectFriendRequest(user1, user2);//No friend request was sent. No friend request can be declined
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca",";;FE;WFEW;FE");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","E.ETHRJTOIHJ");

        user1 = LogInUser.login(user1.getEmail(), ";;FE;WFEW;FE");
        user2 = LogInUser.login(user2.getEmail(), "E.ETHRJTOIHJ");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            FriendsListManager.rejectFriendRequest(user1, user2);
            assertFalse(user1.getFriendRequests().contains(user2.getUserID()));//Asserts that the bob's list of friend requests no longer has gibby in it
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","WPOGORORPOPO][][][]][[][][][][]][][[][[];]LL[P");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "WPOGORORPOPO][][][]][[][][][][]][][[][[];]LL[P");

        try{
            FriendsListManager.deleteFriend(user1, invalidUser);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","3/26/2000 is timmys birthday wish him a happy birthday okay dont forget");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "3/26/2000 is timmys birthday wish him a happy birthday okay dont forget");

        try{
            FriendsListManager.deleteFriend(invalidUser, user1);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount:)");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount:(");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount:)");

        try{
            FriendsListManager.deleteFriend(user1, user2);//Not even friends to begin with. Cannot delete them from friend's list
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","++++++");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","-------");

        user1 = LogInUser.login(user1.getEmail(), "++++++");
        user2 = LogInUser.login(user2.getEmail(), "-------");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            FriendsListManager.acceptFriendRequest(user1, user2);
            FriendsListManager.deleteFriend(user1, user2);
            assertFalse(user1.getFriendsList().contains(user2.getUserID()));//Asserts that the bob's list of friends no longer has gibby in it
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccoun|t");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccoun|t");

        try{
            FriendsListManager.acceptFriendRequest(user1, invalidUser);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","\\pppp||||///");
        User invalidUser = null;

        user1 = LogInUser.login(user1.getEmail(), "\\pppp||||///");

        try{
            FriendsListManager.acceptFriendRequest(invalidUser, user1);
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","yahoosecureaccount!!!!!!!!!!");
        user2  = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","yahoosecureaccount!!!");

        user1 = LogInUser.login(user1.getEmail(), "yahoosecureaccount!!!!!!!!!!");

        try{
            FriendsListManager.acceptFriendRequest(user1, user2);//No friend request was sent. No friend request can be accepted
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
        user1 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "billybobby@yahoo.ca","gibby is my vest friend");
        user2 = RegisterUser.registerAccount(("" + System.currentTimeMillis()).substring(1,13),System.currentTimeMillis() + "gibby@yahoo.ca","i hate bob");

        user1 = LogInUser.login(user1.getEmail(), "gibby is my vest friend");
        user2 = LogInUser.login(user2.getEmail(), "i hate bob");

        try{
            FriendsListManager.sendFriendRequest(user1, user2);
            FriendsListManager.acceptFriendRequest(user1, user2);
            assertTrue(user1.getFriendsList().contains(user2.getUserID()));//Asserts that the bob's list of friends has gibby in it
        } catch (RuntimeException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }
}
