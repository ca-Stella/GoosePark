package project.data.authentication;

import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.NotLoggedInException;

/**
 * UserInformationManager
 *
 * Handles requests to update information about a user
 *
 * @author
 */

public class UserInformationManager {
    /**
     * Change a player's username
     *
     * @param  player Player whose username will be changed
     * @param  newUsername New username for player
     * @throws CannotUpdateUserInformationException If updating is unsuccessful
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeUsername(User player, String newUsername) throws CannotUpdateUserInformationException, NotLoggedInException {
        //check for valid username (make sure username conforms to req, idk what thatll be though)
    }

    /**
     * Change a player's email
     *
     * @param  player Player whose username will be changed
     * @param  newEmail New email for player
     * @throws CannotUpdateUserInformationException If updating is unsuccessful
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeEmail(User player, String newEmail) throws CannotUpdateUserInformationException, NotLoggedInException {
        //check for valid email
    }

    /**
     * Change a player's password
     *
     * @param  player Player whose username will be changed
     * @param  newPassword New password for player
     * @throws CannotUpdateUserInformationException If updating is unsuccessful
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changePassword(User player, String newPassword) throws CannotUpdateUserInformationException, NotLoggedInException {
        //check for valid data (password must meet specific reqs, idk what they are at this time)
    }

    /**
     * Change a player's elo score
     *
     * @param  player Player whose username will be changed
     * @param  newElo New elo score for player
     * @throws CannotUpdateUserInformationException If updating is unsuccessful
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeElo(User player, int newElo) throws CannotUpdateUserInformationException, NotLoggedInException {
        //check for valid data (newElo >= 0 or whatever the min elo is)
    }

    /**
     * Change a player's game history
     *
     * @param  player Player whose username will be changed
     * @param  data Data to add onto existing game history
     * @throws CannotUpdateUserInformationException If updating is unsuccessful
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeGameHistory(User player, GameData data) throws CannotUpdateUserInformationException, NotLoggedInException {
        //double check for valid data (not null GameData for ex)
    }
}
