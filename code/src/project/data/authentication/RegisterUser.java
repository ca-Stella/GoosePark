package project.data.authentication;

import project.data.authentication.exceptions.*;
import project.

/**
 * RegisterUser
 *
 * Handles requests to create an account
 *
 * @author
 */

public class RegisterUser {
    /**
     * Attempts to create a new user account
     *
     * @param username Username for the new account
     * @param email Email for the new account
     * @param password Password for the new account
     * @throws UsernameIsInDatabaseException Throws when the username is already in the database
     * @throws EmailIsTakenException Throws when the email is already in the database
     * @throws InvalidPasswordException Throws when the password does not meet formatting requirements
     * @throws InvalidUsernameException Throws when the username does not meet formatting requirements
     * @throws InvalidEmailException Throws when the email does not exist
     * @return An instance of User based on given information
     * @author Person1
     */
    static public User registerAccount(String username, String email, String password) throws UsernameIsInDatabaseException, EmailIsTakenException, InvalidPasswordException, InvalidUsernameException, InvalidEmailException{
        //Check if the given username is already in the database. If yes then throw the UsernameIsInDatabaseException

        //Check if the given email is already in the database. If yes then throw the EmailIsTakenException
        //Check if the given password meets formatting requirements. If no then throw InvalidPasswordException
        //Check if the given username meets formatting requirements. If no then throw InvalidUsernameException
        //Check if the given email exists. If no then throw InvalidEmailException
        return new User(username, email, password);
    }
}
