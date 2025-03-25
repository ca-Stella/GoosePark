package project.data.authentication;

import project.data.authentication.exceptions.UserDoesNotExistException;

/**
 * FriendsListManager
 *
 * Handles requests relating to a user's friends
 *
 * @author
 */

public class FriendsListManager {
    /**
     * Send a friend request to a player
     *
     * @param  player Player that the request will be sent to
     * @param  playerToAdd Player that sends the request
     * @throws UserDoesNotExistException If either player or playerToAdd cannot be found in the database
     * @author Person1
     */
    static public void sendFriendRequest(User player, User playerToAdd) throws UserDoesNotExistException {
        //code
    }

    /**
     * Reject a player's friend request
     *
     * @param  player Player that rejects another player's friend request
     * @param  playerToReject Player whose friend request is rejected
     * @throws UserDoesNotExistException If either player cannot be found in the database or playerToReject is not in player's friend requests
     * @author Person1
     */
    static public void rejectFriendRequest(User player, User playerToReject) throws UserDoesNotExistException{
        //code
    }

    /**
     * Accept a player's friend request
     *
     * @param  player Player that accepts another player's friend request
     * @param  playerToAccept Player whose friend request is accepted
     * @throws UserDoesNotExistException If either player cannot be found in the database or playerToAccept is not in player's friend requests
     * @author Person1
     */
    static public void acceptFriendRequest(User player, User playerToAccept) throws UserDoesNotExistException{
        //code
    }

    /**
     * Delete a friend from a player's friends list
     *
     * @param  player Player that removes someone from their friends list
     * @param  playerToDelete Player that will be deleted from another player's friends list
     * @throws UserDoesNotExistException If either player cannot be found in the database or playerToDelete is not in player's friends list
     * @author Person1
     */
    static public void deleteFriend(User player, User playerToDelete) throws UserDoesNotExistException{
        //code
    }
}
