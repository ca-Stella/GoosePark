package project.data.authentication;

import project.data.authentication.exceptions.*;

/**
 * RegisterUser
 *
 * Handles requests to create an account
 *
 * @author
 */

public class RegisterUser {
    /**
     * Creates a new user account
     *
     * @param username Username for the new account
     * @param email Email for the new account
     * @param password Password for the new account
     * @return An instance of User based on given information
     * @author Person1
     */
    static public User registerAccount(String username, String email, String password){
        return new User(username, email, password);
    }

    /**
     * Checks if the given username already exists
     *
     * @param  username Username for the account
     * @throws IsUsernameInDatabaseException Throws when the username is already in the database
     * @author Person1
     */
    static private void isUsernameInDatabase(String username) throws IsUsernameInDatabaseException {
        //code
    }

    /**
     * Checks if the given email is already being used
     *
     * @param  email Email for the account
     * @throws IsEmailTakenException Throws when the email is already in the database
     * @author Person1
     */
    static private void isEmailTaken(String email) throws IsEmailTakenException {
        //code
    }

    /**
     * Checks if the given password meets formatting specifications
     *
     * @param  password Password to check
     * @throws ValidatePasswordException Throws when the password does not meet formatting requirements
     * @author Person1
     */
    static private void validatePassword(String password) throws ValidatePasswordException {
        //code
    }

    /**
     * Checks if the given username meets formatting specifications
     *
     * @param  username Username to check
     * @throws ValidateUsernameException Throws when the username does not meet formatting requirements
     * @author Person1
     */
    static private void validateUsername(String username) throws ValidateUsernameException {
        //code
    }

    /**
     * Checks if the given email exists
     *
     * @param  email Email to check
     * @throws ValidateEmailException Throws when the email does not exist
     * @author Person1
     */
    static private void validateEmail(String email) throws ValidateEmailException {
        //code
    }
}
