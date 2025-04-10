package project.data.authentication;

import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.UserDoesNotExistException;
import project.data.authentication.exceptions.NotLoggedInException;

/**
 * FriendsListManager
 *
 * Handles requests relating to a user's friends
 *
 * @author Jason Duong
 */

public class FriendsListManager {
    /**
     * Send a friend request to a player
     *
     * @param  player Player that the request will be sent to
     * @param  playerToAdd Player that sends the request
     * @throws UserDoesNotExistException If either player or playerToAdd are null. See exception message for details
     * @throws NotLoggedInException If playerToAdd is not logged in
     * @author Jason Duong
     */
    static public void sendFriendRequest(User player, User playerToAdd) throws UserDoesNotExistException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("player is null");
        } else if (playerToAdd == null){
            throw new UserDoesNotExistException("playerToAdd is null");
        }
        //--------------------------------

        //--Checks if the playerToAdd is logged in--
        if (!playerToAdd.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("playerToAdd not logged in");
        }
        //-------------------------------------

        //--playerToAdd sends a friend request to player--
        player.addFriendRequest(playerToAdd.getUserID());
        //------------------------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Reject a player's friend request
     *
     * @param  player Player that rejects another player's friend request
     * @param  playerToReject Player whose friend request is rejected
     * @throws UserDoesNotExistException If either player or playerToReject are null. See exception message for details
     * @throws CannotUpdateUserInformationException If playerToReject never sent a friend request to player (cannot remove a request that isn't there)
     * @throws NotLoggedInException If player is not logged in
     * @author Jason Duong
     */
    static public void rejectFriendRequest(User player, User playerToReject) throws UserDoesNotExistException, NotLoggedInException, CannotUpdateUserInformationException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("player is null");
        } else if (playerToReject == null){
            throw new UserDoesNotExistException("playerToReject is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if playerToReject sent a friend request to player--
        if (!player.getFriendRequests().contains(playerToReject.getUserID())){
            throw new CannotUpdateUserInformationException("playerToReject never sent a friend request to reject");
        }
        //------------------------------------------------------------

        //--player rejects playerToReject's friend request--
        player.removeFriendRequest(playerToReject.getUserID());
        //--------------------------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Accept a player's friend request
     *
     * @param  player Player that accepts another player's friend request
     * @param  playerToAccept Player whose friend request is accepted
     * @throws UserDoesNotExistException If either player or playerToAccept are null. See exception message for details
     * @throws CannotUpdateUserInformationException If playerToAccept never sent a friend request to player
     * @throws NotLoggedInException If player is not logged in
     * @author Person1
     */
    static public void acceptFriendRequest(User player, User playerToAccept) throws UserDoesNotExistException, NotLoggedInException, CannotUpdateUserInformationException{
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("player is null");
        } else if (playerToAccept == null){
            throw new UserDoesNotExistException("playerToAccept is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if playerToAccept sent a friend request to player--
        if (!player.getFriendRequests().contains(playerToAccept.getUserID())){
            throw new CannotUpdateUserInformationException("playerToAccept never sent a friend request to accept");
        }
        //------------------------------------------------------------

        //--player accepts playerToAccept's friend request--
        player.addFriend(playerToAccept.getUserID());
        //--------------------------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Delete a friend from a player's friends list
     *
     * @param  player Player that removes someone from their friends list
     * @param  playerToDelete Player that will be deleted from another player's friends list
     * @throws UserDoesNotExistException If either player or playerToDelete are null. See exception message for details
     * @throws CannotUpdateUserInformationException If playerToDelete is not on player's friends list
     * @throws NotLoggedInException If player is not logged in
     * @author Person1
     */
    static public void deleteFriend(User player, User playerToDelete) throws UserDoesNotExistException, NotLoggedInException, CannotUpdateUserInformationException{
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("player is null");
        } else if (playerToDelete == null){
            throw new UserDoesNotExistException("playerToDelete is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if playerToDelete is on player's friends list--
        if (!player.getFriendsList().contains(playerToDelete.getUserID())){
            throw new CannotUpdateUserInformationException("playerToDelete is not on player's friends list");
        }
        //--------------------------------------------------------

        //--player deletes playerToDelete from their friends list--
        player.removeFriend(playerToDelete.getUserID());
        //---------------------------------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }
}
