package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.UserDoesNotExistException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in FriendsListManager perform as expected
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
        User validUser = RegisterUser.registerAccount("bobbbb","billybobby@yahoo.ca","yahoosecureaccount__");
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
        User validUser = RegisterUser.registerAccount("bobbbb","billybobby@yahoo.ca","yahoosecureaccount__");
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
        User validUser = RegisterUser.registerAccount("bbbbob","billybobby@yahoo.ca","yahoosecureaccount+_+_");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount__+");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            assertEquals(validUser2.getUserID(), validUser.getFriendRequests().get(validUser.getFriendRequests().size() -1));//Asserts that the most recent friend request of bob is gibby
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
        User validUser = RegisterUser.registerAccount("bob_bob","billybobby@yahoo.ca","y_a_hoosecureaccount");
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
        User validUser = RegisterUser.registerAccount("b__o__b","billybobby@yahoo.ca","yahoosecureaccount<>");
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
        User validUser = RegisterUser.registerAccount("timmybobbyjo","billybobby@yahoo.ca","yahoosecureaccount{}{}");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","AHHHH{H{H{{H{H{}H{}{}");

        try{
            FriendsListManager.rejectFriendRequest(validUser, invalidUser);//No friend request was sent. No friend request can be declined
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
        User validUser = RegisterUser.registerAccount("GHEIURG","billybobby@yahoo.ca",";;FE;WFEW;FE");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","E.ETHRJTOIHJ");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.rejectFriendRequest(validUser, validUser2);
            assertFalse(validUser.getFriendRequests().contains(validUser2.getUserID()));//Asserts that the bob's list of friend requests no longer has gibby in it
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
        User validUser = RegisterUser.registerAccount("bo123b","billybobby@yahoo.ca","WPOGORORPOPO][][][]][[][][][][]][][[][[];]LL[P");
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
        User validUser = RegisterUser.registerAccount("bobhii","billybobby@yahoo.ca","3/26/2000 is timmys birthday wish him a happy birthday okay dont forget");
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
        User validUser = RegisterUser.registerAccount("bokjb","billybobby@yahoo.ca","yahoosecureaccount:)");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount:(");

        try{
            FriendsListManager.deleteFriend(validUser, invalidUser);//Not even friends to begin with. Cannot delete them from friend's list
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
        User validUser = RegisterUser.registerAccount("turnip","billybobby@yahoo.ca","++++++");
        User validUser2 = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","-------");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            FriendsListManager.deleteFriend(validUser, validUser2);
            assertFalse(validUser.getFriendsList().contains(validUser2.getUserID()));//Asserts that the bob's list of friends no longer has gibby in it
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
        User validUser = RegisterUser.registerAccount("bobki","billybobby@yahoo.ca","yahoosecureaccoun|t");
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
        User validUser = RegisterUser.registerAccount("kamsky","billybobby@yahoo.ca","\\pppp||||///");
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
        User validUser = RegisterUser.registerAccount("bob!!!","billybobby@yahoo.ca","yahoosecureaccount!!!!!!!!!!");
        User invalidUser = RegisterUser.registerAccount("gibby","gibby@yahoo.ca","yahoosecureaccount!!!");

        try{
            FriendsListManager.acceptFriendRequest(validUser, invalidUser);//No friend request was sent. No friend request can be accepted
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
        User validUser = RegisterUser.registerAccount("bob!!!","billybobby@yahoo.ca","gibby is my vest friend");
        User validUser2 = RegisterUser.registerAccount("gibby!!","gibby@yahoo.ca","i hate bob");

        try{
            FriendsListManager.sendFriendRequest(validUser, validUser2);
            FriendsListManager.acceptFriendRequest(validUser, validUser2);
            assertTrue(validUser.getFriendsList().contains(validUser2.getUserID()));//Asserts that the bob's list of friends has gibby in it
        } catch (UserDoesNotExistException e){
            assert false;//Intentionally fails the test because no exception should be thrown
        }
    }
}
