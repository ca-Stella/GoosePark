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
        Pattern p = Pattern.compile("^(?![_.-])[A-Za-z0-9._%+-]+(?:[A-Za-z0-9._%+-]*[A-Za-z0-9])?@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        if (Database.readAllUsersFromDB() != null) {
            for(User u: Database.readAllUsersFromDB()) {
                if (u.getUsername().equals(username)) {
                    throw new UsernameIsInDatabaseException("Username is already taken!");
                }
                if (u.getEmail().equals(username)) {
                    throw new EmailIsTakenException("There is already an account associated with this email!");
                }
            }
        }
        if (username.isBlank()) {
            throw new InvalidUsernameException("Username cannot be empty!");
        }
        if (username.contains(" ")){
            throw new InvalidUsernameException("Username cannot contain spaces!");
        }
        if (password.length()<6||password.matches("[A-Za-z0-9]+")){
            throw new InvalidPasswordException("Password must be 6 or more characters long and contain a special character.");
        }
        if (!p.matcher(email).matches()){
            throw new InvalidEmailException("Email is not recognized!");
        }

        String encrypted_password = PasswordUtility.hashPassword(password);

        return new User(username, email, encrypted_password, UUID.randomUUID().toString());
    }
}
