package project.data.authentication;

import project.data.authentication.exceptions.AccountLockedException;
import project.data.authentication.exceptions.PasswordDoesNotMatchException;
import project.data.authentication.exceptions.ValidateEmailException;
import project.data.profile.User;

/**
 * LogInUserSession
 *
 * Handles requests to log into an account
 *
 * @author
 */

public class LogInUserSession {
    //-------CLASS ATTRIBUTES------
    private int MAX_NUMBER_OF_LOGIN_ATTEMPTS = -1;//**DEV NOTE** --> Change number later once formally decided
    //---END OF CLASS ATTRIBUTES---

    /**
     * Constructor to create an instance of LogInUserSession
     *
     * @author Person1
     */
    public LogInUserSession (){
        //code? maybe blank constructor?
    }

    /**
     * Logs in the user
     *
     * @param  email The user's email
     * @param  password The user's password
     * @return The user object that corresponds to the email given if password is correct, or null if incorrect
     * @throws AccountLockedException If too many failed login attempts have been made and the account is locked
     * @author Person1
     */
    public User login(String email, String password) throws AccountLockedException {
        //Main method for this class, others are helper methods that this calls
        //If user.getAccountLockedStatus() == true then throw AccountLockedException
        //call isEmailInDatabase() -> if exception is caught then return null
        //Find the User object associated with email in database
        //call checkIfPasswordMatches() -> if exception is caught then
        // if user.getNumberOfLoginAttempts() >= MAX_NUMBER_OF_LOGIN_ATTEMPTS then
        //      user.setAccountLockedStatus() = true;
        // user.setNumberOfLoginAttempts(user.getNumberOfLoginAttempts()++)
        // return null
        //user.setLoginStatus(true)
        //return user
        return null;
    }

    /**
     * Checks if the given email is in the database
     *
     * @param  email Email to check
     * @throws ValidateEmailException If email cannot be found in the database
     * @author Person1
     */
    private void isEmailInDatabase(String email) throws ValidateEmailException {
        //code
    }

    /**
     * Checks if the given password matches that in the database for a given email
     *
     * @param  email Email to check
     * @param  password Password to check
     * @throws PasswordDoesNotMatchException If password does not match
     * @author Person1
     */
    private void checkIfPasswordMatches(String email, String password) throws PasswordDoesNotMatchException {
        //code
    }
}
