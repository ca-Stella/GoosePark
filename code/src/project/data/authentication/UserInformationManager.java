package project.data.authentication;

import project.data.authentication.exceptions.CannotUpdateUserInformationException;
import project.data.authentication.exceptions.NotLoggedInException;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.util.ArrayList;

/**
 * UserInformationManager
 *
 * Handles requests to update information about a user
 *
 * @author Jason Duong
 */

public class UserInformationManager {
    /**
     * Change a player's username
     *
     * @param  player Player whose username will be changed
     * @param  newUsername New username for player
     * @throws CannotUpdateUserInformationException If the given parameters not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Jason Duong
     */
    static public void changeUsername(User player, String newUsername) throws CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new CannotUpdateUserInformationException("Cannot change username. User is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getAccountLockedStatus()){//Player is not logged in
            throw new NotLoggedInException("Cannot change username. User is not logged in");
        }
        //-------------------------------------

        //--Checks if the new username is taken--
        ArrayList<User> listOfAllPlayers = Database.readAllUsersFromDB();//Gets the list of every player in the database

        //For each loop that iterates through every player in the database
        for (User nextPlayer : listOfAllPlayers) {//Gets the next player in the list
            if (nextPlayer.getUsername().equals(newUsername)) {//If there's a player with the same username
                throw new CannotUpdateUserInformationException("Cannot update user information. Username already exists");
            }
        }
        //---------------------------------------

        //--Checks if the new username is too short (< 5) or too long (> 12)--
        if (newUsername.length() < 5){//The new username is too short
            throw new CannotUpdateUserInformationException("Cannot update user information. Username is too short");
        } else if (newUsername.length() > 12){//The new username is too long
            throw new CannotUpdateUserInformationException("Cannot update user information. Username is too long");
        }
        //--------------------------------------------------------------------

        //--Checks if the new username contains any spaces--
        if (newUsername.contains(" ")){//If the new username contains any spaces
            throw new CannotUpdateUserInformationException("Cannot update user information. Username contains a space");
        }
        //--------------------------------------------------

        //--Updates username--
        player.setUsername(newUsername);//Changes the player's username once all input checks have been passed
        //--------------------
    }

    /**
     * Change a player's email
     *
     * @param  player Player whose username will be changed
     * @param  newEmail New email for player
     * @throws CannotUpdateUserInformationException If the given parameters not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeEmail(User player, String newEmail) throws CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new CannotUpdateUserInformationException("Cannot change email. User is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getAccountLockedStatus()){//Player is not logged in
            throw new NotLoggedInException("Cannot change email. User is not logged in");
        }
        //-------------------------------------

        //--Checks if the email is in the format of 'text@text.text'--
        //------------------------------------------------------------

        //--Updates email--
        //-----------------
    }

    /**
     * Change a player's password
     *
     * @param  player Player whose username will be changed
     * @param  newPassword New password for player
     * @throws CannotUpdateUserInformationException If the given parameters not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changePassword(User player, String newPassword) throws CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new CannotUpdateUserInformationException("Cannot change password. User is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getAccountLockedStatus()){//Player is not logged in
            throw new NotLoggedInException("Cannot change password. User is not logged in");
        }
        //-------------------------------------

        //--Checks if the password is <6--
        //--------------------------------

        //--Checks if the password contains no special characters--
        //---------------------------------------------------------

        //--Updates password--
        //--------------------
    }

    /**
     * Change a player's elo score
     *
     * @param  player Player whose username will be changed
     * @param  newElo New elo score for player
     * @param  gameType The game whose associated elo rank will change in
     * @throws CannotUpdateUserInformationException If the given parameters not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Jason Duong
     */
    static public void changeElo(User player, int newElo, MatchManager.GameType gameType) throws CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new CannotUpdateUserInformationException("Cannot change elo. User is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getAccountLockedStatus()){//Player is not logged in
            throw new NotLoggedInException("Cannot change elo. User is not logged in");
        }
        //-------------------------------------

        //--Check if the new elo is <0--
        if (newElo < 0){//Elo provided is negative
            throw new CannotUpdateUserInformationException("Cannot change elo. Given elo rank is negative");
        }
        //------------------------------

        //--Check if the new elo is above the set maximum--
        //may add depending on ldb team
        //-------------------------------------------------

        //--Update the player's elo rank--
        player.setElo(gameType, newElo);
        //--------------------------------
    }

    /**
     * Change a player's game history
     *
     * @param  player Player whose username will be changed
     * @param  data Data to add onto existing game history
     * @throws CannotUpdateUserInformationException If the given parameters not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Person1
     */
    static public void changeGameHistory(User player, GameData data) throws CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new CannotUpdateUserInformationException("Cannot change game history. User is null");
        }
        //--------------------------------

        //--Checks if the player is logged in--
        if (!player.getAccountLockedStatus()){//Player is not logged in
            throw new NotLoggedInException("Cannot change game history. User is not logged in");
        }
        //-------------------------------------

        //--Checks if data.getGameID() returns a proper game ID--
        //-------------------------------------------------------

        //--Checks if data.getChangeInElo() will not reduce the player's elo past 0 if applicable--
        //-----------------------------------------------------------------------------------------

        //--Checks if data.getOpponentID() returns a valid ID that corresponds to a player in the database--
        //--------------------------------------------------------------------------------------------------

        //--Update user's game history--
        player.setGameHistory(data);
        //------------------------------
    }
}
