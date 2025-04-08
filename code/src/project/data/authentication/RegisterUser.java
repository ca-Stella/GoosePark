package project.data.authentication;

import project.data.authentication.exceptions.*;
import project.net.Client;

import java.util.regex.Pattern;
import java.util.UUID;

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
     * @author Nick Holt
     */
    static public User registerAccount(String username, String email, String password) throws UsernameIsInDatabaseException, EmailIsTakenException, InvalidPasswordException, InvalidUsernameException, InvalidEmailException{
        // Compiles pattern to check if a String is a valid email:
            // - Local part must not start with _.-
            // - Local part contains at least one alphanumeric or ._%+-
            // - Local part ends with an alphanumeric character
            // - @ symbol follows local part
            // - Domain name must be formed by a combination (at least one) of alphanumeric characters, '.', and '-'
            // - A dot must follow the domain name, before the domain extension
            // - The domain extension must be at least 2 characters

        Pattern p = Pattern.compile("^(?![_.-])[A-Za-z0-9._%+-]+(?:[A-Za-z0-9._%+-]*[A-Za-z0-9])?@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        // Iterates through the database of users to checking for potential violations
        if (Database.readAllUsersFromDB() != null) {
            for(User u: Database.readAllUsersFromDB()) {
                if (u != null) {
                    // If the username already is being used by a User in the database, throws an exception
                    if (u.getUsername().equals(username)) {
                        throw new UsernameIsInDatabaseException("Username is already taken!");
                    }
                    // If the email is already being used by a User in the database, throws an exception
                    if (u.getEmail().equals(username)) {
                        throw new EmailIsTakenException("There is already an account associated with this email!");
                    }
                }

            }
        }
        // Checks if is username is blank (null or empty), and throws an exception if so
        if (username.isBlank()) {
            throw new InvalidUsernameException("Username cannot be empty!");
        }
        // Checks if username contains spaces, and throws an exception if so
        if (username.contains(" ")){
            throw new InvalidUsernameException("Username cannot contain spaces!");
        }
        // Checks if is username contains enough characters (6), and throws an exception if not
        if (password.length()<6){
            throw new InvalidPasswordException("Password must be 6 or more characters long.");
        }
        // Checks if is username contains too many characters (more than 12), and throws an exception if so
        if (password.length()>20){
            throw new InvalidPasswordException("Password must be 20 or fewer characters long.");
        }
        // Checks if is username contains anything other than alphanumeric characters, and throws an exception if not
        if (password.matches("[A-Za-z0-9]+")){
            throw new InvalidPasswordException("Password must contain a special character.");
        }
        // Checks if email matches email pattern, and throws an exception if not
        if (!p.matcher(email).matches()){
            throw new InvalidEmailException("Email is not recognized!");
        }
        // Hashes password before storing in database
        String hashed_password = PasswordUtility.hashPassword(password);
        User user = new User(username, email, hashed_password, Database.generateUserID());
        Database.addUserToDB(user);
        // Returns new constructed User
        return user;
    }
}
