package project.data.authentication;

import project.data.authentication.exceptions.AccountLockedException;
import project.data.authentication.exceptions.PasswordDoesNotMatchException;
import project.data.authentication.exceptions.InvalidEmailException;
import project.net.Client;

/**
 * LogInUserSession
 *
 * Handles requests to log into an account
 *
 * @author Jason Duong
 */

public class LogInUser {
    /**
     * Logs the user in
     *
     * @param email    The user's email
     * @param password The user's password
     * @return The user object that corresponds to the email given
     * @throws AccountLockedException        If too many failed login attempts have been made and the account is locked
     * @throws InvalidEmailException         If the user gave the wrong email (an email that is not registered with an account)
     * @throws PasswordDoesNotMatchException If the user gave the wrong password for the corresponding email they gave
     * @author Jason Duong
     */
    static public User login(String email, String password) throws AccountLockedException, InvalidEmailException, PasswordDoesNotMatchException {
        //--Checks if the given email is associated to an account--
        User player = Database.readUserFromDBWithEmail(email);//Call the database to return a User object that corresponds with the email provided
        if (player == null) {//The given email does not exist in the database
            throw new InvalidEmailException("Email is not in the database");
        }
        //---------------------------------------------------------

        //--Checks if the User associated with the given email is locked--
        if (player.getAccountLockedStatus()) {//If the player's account is locked
            throw new AccountLockedException("User account is locked. Must be unlocked before attempting to log in");
        }
        //----------------------------------------------------------------

        //--Checks if the given password matches the password associated with the given email--
        if (!PasswordUtility.verifyPassword(password,player.getPassword())) {//The provided password does not match the password associated with the given email
            player.setNumberOfLoginAttempts(player.getNumberOfLoginAttempts() + 1);//Increases the number of login attempts by 1
            if (player.getNumberOfLoginAttempts() >= 5) {//Player has reached the number of allowed log in attempts (5)
                player.setAccountLockedStatus(true);//Locks the user's account after they failed to log in 5 times
            }
            Database.updateUserInfoDB(player);//Updates the user in the database
            throw new PasswordDoesNotMatchException("");
        }
        //-------------------------------------------------------------------------------------

        //--Return the User object associated with the email--
        player.setNumberOfLoginAttempts(0);//Resets the number of log in attempts after the user successfully logged in
        player.setLoginStatus(true);//Changes log in state to signify that the user is logged in
        Database.updateUserInfoDB(player);//Updates the user in the database
        Client.loginUser(player);//Sends a login request to the server
        return player;
        //----------------------------------------------------
    }
}