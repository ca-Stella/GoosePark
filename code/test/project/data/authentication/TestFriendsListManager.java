package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.AccountLockedException;
import project.data.authentication.exceptions.UserDoesNotExistException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in TestFriendsListManager perform as expected
 *
 * @author Jason Duong
 */

public class TestFriendsListManager {
    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestInvalidUser1() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.sendFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.sendFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.sendFriendRequest() correctly sends a friend request to a user
     *
     * @author Jason Duong
     */
    @Test
    public void sendFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            assertEquals(validUser2, validUser.getFriendRequests().getLast());//Asserts that the most recent friend request of bob is gibby
        } catch (UserDoesNotExistException e){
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
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.rejectFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.rejectFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestInvalidUser3() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.rejectFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.rejectFriendRequest() correctly removes a friend request from a user
     *
     * @author Jason Duong
     */
    @Test
    public void rejectFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.rejectFriendRequest(validUser, validUser2);
            assertFalse(validUser.getFriendRequests().contains(validUser2));//Asserts that the bob's list of friend requests no longer has gibby in it
        } catch (UserDoesNotExistException e){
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
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.deleteFriend(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendInvalidUser2() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.deleteFriend(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendInvalidUser3() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.deleteFriend(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.deleteFriend() correctly removes a friend from a user
     *
     * @author Jason Duong
     */
    @Test
    public void deleteFriendValidInput() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            FriendsListManager.deleteFriend(validUser, validUser2);
            assertFalse(validUser.getFriendsList().contains(validUser2));//Asserts that the bob's list of friends no longer has gibby in it
        } catch (UserDoesNotExistException e){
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
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.acceptFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestInvalidUser2() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = null;

        try{
            FriendsListManager.acceptFriendRequest(invalidUser, validUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly throws a UserDoesNotExistException
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestInvalidUser3() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.acceptFriendRequest(validUser, invalidUser);
            assert false;//If exception was not caught after calling method
        } catch (UserDoesNotExistException e){
            assert true;//Intentionally allows the test to pass because expected exception was caught
        }
    }

    /**
     * Tests if FriendsListManager.acceptFriendRequest() correctly adds a friend from a user's friend requests
     *
     * @author Jason Duong
     */
    @Test
    public void acceptFriendRequestValidInput() {
        User validUser = RegisterUser.registerAccount("bob","billybobby@yahoo.ca","yahoosecureaccount");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            assertTrue(validUser.getFriendsList().contains(validUser2));//Asserts that the bob's list of friends has gibby in it
        } catch (UserDoesNotExistException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }
}
