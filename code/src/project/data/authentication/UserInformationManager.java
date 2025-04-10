package project.data.authentication;

import project.data.authentication.exceptions.*;
import project.data.matchmaking.MatchManager;

import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/**
 * UserInformationManager
 *
 * Handles requests to update information about a user
 *
 * @author Jason Duong
 */

public class UserInformationManager {
    static EmailVerificationSession session = new EmailVerificationSession();
    /**
     * Change a player's username
     *
     * @param  player Player whose username will be changed
     * @param  newUsername New username for player
     * @throws UserDoesNotExistException If the player is null
     * @throws UsernameIsInDatabaseException If the new username is already taken
     * @throws InvalidUsernameException If the new username violates formatting requirements. Specific details mentioned in message
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Jason Duong
     */
    static public void changeUsername(User player, String newUsername) throws InvalidUsernameException, UsernameIsInDatabaseException, UserDoesNotExistException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user's username is the same--
        if (player.getUsername().equals(newUsername)) {
            return;
        }
        //--------------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Send the user an OTP before they are able to change the username--
        //session.sendEmailOTP(player.getEmail());
        //session.validateOTP(, player.getEmail());
        //--Checks if the new username is taken--
        ArrayList<User> listOfAllPlayers = Database.readAllUsersFromDB();//Gets the list of every player in the database

        //For each loop that iterates through every player in the database
        for (User nextPlayer : listOfAllPlayers) {//Gets the next player in the list
            if (nextPlayer.getUsername().equals(newUsername)) {//If there's a player with the same username
                throw new UsernameIsInDatabaseException("");
            }
        }
        //---------------------------------------

        //--Checks if the new username is too short (< 6) or too long (> 20)--
        if (newUsername.length() < 6){//The new username is too short
            throw new InvalidUsernameException("Username is too short");
        } else if (newUsername.length() > 20){//The new username is too long
            throw new InvalidUsernameException("Username is too long");
        }
        //--------------------------------------------------------------------

        //--Checks if the new username contains any spaces--
        if (newUsername.contains(" ")){//If the new username contains any spaces
            throw new InvalidUsernameException("Username contains a space");
        }
        //--------------------------------------------------

        //--Updates username--
        player.setUsername(newUsername);//Changes the player's username once all input checks have been passed
        //--------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Change a player's email
     *
     * @param  player Player whose email will be changed
     * @param  newEmail New email for player
     * @throws UserDoesNotExistException If the given user is null
     * @throws EmailIsTakenException If the new email already exists in the database
     * @throws InvalidEmailException If the new email violates formatting requirements ('text@text.text')
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Nick Holt, Jason Duong
     */
    static public void changeEmail(User player, String newEmail) throws UserDoesNotExistException, EmailIsTakenException, InvalidEmailException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user's email is the same--
        if (player.getEmail().equals(newEmail)) {
            return;
        }
        //-----------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if the new email is taken--
        ArrayList<User> listOfAllPlayers = Database.readAllUsersFromDB();//Gets the list of every player in the database

        //For each loop that iterates through every player in the database
        for (User nextPlayer : listOfAllPlayers) {//Gets the next player in the list
            if (nextPlayer.getEmail().equals(newEmail)) {//If there's a player with the same email
                throw new EmailIsTakenException("");
            }
        }
        //---------------------------------------

        //--Checks if the email is in the format of 'text@text.text'--
        Pattern p = Pattern.compile("^(?![_.-])[A-Za-z0-9._%+-]+(?:[A-Za-z0-9._%+-]*[A-Za-z0-9])?@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");//Creates a regex expression in the form of 'text@text.text'
        if (!p.matcher(newEmail).matches()){//If the new email does not match the above regex expression
            throw new InvalidEmailException("");
        }
        //------------------------------------------------------------

        //--Updates email--
        player.setEmail(newEmail);
        //-----------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Change a player's password
     *
     * @param  player Player whose password will be changed
     * @param  newPassword New password for player
     * @throws UserDoesNotExistException If the user is null
     * @throws InvalidPasswordException If the new password violates formatting requirements. See exception message for details
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Nick Holt, Jason Duong
     */
    static public void changePassword(User player, String newPassword) throws UserDoesNotExistException, NotLoggedInException, InvalidPasswordException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user's password is the same--
        if (player.getPassword().equals(newPassword)) {
            return;
        }
        //--------------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if the password is <6--
        if (newPassword.length() < 6){
            throw new InvalidPasswordException("Password is too short (< 6 characters)");
        }
        //--------------------------------

        //--Checks if the password contains no special characters--
        if (newPassword.matches("[A-Za-z0-9]+")){//The new password matches a regex expression of no special characters
            throw new InvalidPasswordException("Password contains no special characters");
        }
        //---------------------------------------------------------

        //--Updates password--
        player.setPassword(PasswordUtility.hashPassword(newPassword));
        //--------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Change a player's elo score
     *
     * @param  player Player whose elo score will be changed
     * @param  newElo New elo score for player
     * @param  gameType The game whose associated elo rank will change in
     * @throws UserDoesNotExistException If the user is null
     * @throws CannotUpdateUserInformationException If the new elo violates formatting requirements. See exception message for more details
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Jason Duong
     */
    static public void changeElo(User player, int newElo, MatchManager.GameType gameType) throws UserDoesNotExistException, CannotUpdateUserInformationException, NotLoggedInException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user's elo is the same--
        if (player.getElo(gameType) == newElo) {
            return;
        }
        //---------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Check if the new elo is <0--
        if (newElo < 0){//Elo provided is negative
            throw new CannotUpdateUserInformationException("Given elo rank is negative");
        }
        //------------------------------

        //--Update the player's elo rank--
        player.setElo(gameType, newElo);
        //--------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Change a player's game history
     *
     * @param  player Player whose game history will be changed
     * @param  data Data to add onto existing game history
     * @throws UserDoesNotExistException If the player is null or the opponent does not exist. See exception message for more details
     * @throws CannotUpdateUserInformationException If the given parameters do not follow proper formatting (specific violations mentioned in exception message)
     * @throws NotLoggedInException If player is not logged in but attempts to change their information
     * @author Jason Duong
     */
    static public void changeGameHistory(User player, GameData data) throws CannotUpdateUserInformationException, NotLoggedInException, UserDoesNotExistException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user already has this game in their history--
        if (player.getGameHistory().contains(data)) {
            return;
        }
        //------------------------------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Checks if data.getGameID() returns a proper game ID--
        if (!(data.getGameID().substring(0,3).equalsIgnoreCase("CHS") || data.getGameID().substring(0,3).equalsIgnoreCase("TTT") || data.getGameID().substring(0,3).equalsIgnoreCase("CT4"))){//Checks if gameID does not pertain to an actual game
            throw new CannotUpdateUserInformationException("Invalid game ID");
        }
        //-------------------------------------------------------

        //--Checks if data.getChangeInElo() will not reduce the player's elo past 0 if applicable--
        if (data.getGameID().substring(0,3).equalsIgnoreCase("CHS")){//Game ID is for chess
            if ((player.getElo(MatchManager.GameType.CHESS) + data.getChangeInElo()) < 0){//If the user's elo will be negative after the elo changes (cannot have negative elo)
                throw new CannotUpdateUserInformationException("Elo cannot be negative after game session");
            }
        } else if (data.getGameID().substring(0,3).equalsIgnoreCase("CT4")){//Game ID is for connect 4
            if ((player.getElo(MatchManager.GameType.CONNECT4) + data.getChangeInElo()) < 0){//If the user's elo will be negative after the elo changes (cannot have negative elo)
                throw new CannotUpdateUserInformationException("Elo cannot be negative after game session");
            }
        } else {//Game ID is for tic tac toe
            if ((player.getElo(MatchManager.GameType.TIC_TAC_TOE) + data.getChangeInElo()) < 0){//If the user's elo will be negative after the elo changes (cannot have negative elo)
                throw new CannotUpdateUserInformationException("Elo cannot be negative after game session");
            }
        }
        //-----------------------------------------------------------------------------------------

        //--Checks if data.getOpponentID() returns a valid ID that corresponds to a player in the database--
        if (Database.readUserFromDBWithUID(data.getOpponentID()) == null){//If there is no user with this user ID in the database
            throw new UserDoesNotExistException("Opponent ID cannot be found in the database");
        }
        //--------------------------------------------------------------------------------------------------

        //--Checks if change in elo matches the game result (cannot gain elo if you lose)--
        if ((data.getChangeInElo() > 0 && data.getGameResult() == GameData.GameResult.DEFEAT) || (data.getChangeInElo() < 0 && data.getGameResult() == GameData.GameResult.WIN)){
            throw new CannotUpdateUserInformationException("Illegal change in elo after game result");
        }
        //---------------------------------------------------------------------------------

        //--Update user's game history--
        player.setGameHistory(data);
        //------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }

    /**
     * Change a player's avatar
     *
     * @param  player Player whose avatar will be changed
     * @param  newAvatar Enum that represents the new avatar that replaces the current one
     * @throws UserDoesNotExistException If the player is null
     * @throws NotLoggedInException If player is not logged in but attempts to change their avatar
     * @author Jason Duong
     */
    static public void changeAvatar(User player, ProfileAvatar newAvatar) throws NotLoggedInException, UserDoesNotExistException {
        //--Checks if the player is null--
        if (player == null){
            throw new UserDoesNotExistException("User is null");
        }
        //--------------------------------

        //--Check if the user's avatar is the same--
        if (player.getCurrentAvatar().equals(newAvatar)) {
            return;
        }
        //------------------------------------------

        //--Checks if the player is logged in--
        if (!player.getLoginStatus()){//Player is not logged in
            throw new NotLoggedInException("");
        }
        //-------------------------------------

        //--Updates the player's avatar--
        player.setProfileAvatar(newAvatar);
        //-------------------------------

        Database.updateUserInfoDB(player);//Updates the user in the database
    }
}
