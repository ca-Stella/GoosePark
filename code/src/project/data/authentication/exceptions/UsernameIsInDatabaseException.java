package project.data.authentication.exceptions;

/**
 * IsUsernameInDatabaseException
 *
 * Throws a custom exception when the user's username is already taken during account registration or does not exist during account login
 *
 * @author
 */

public class UsernameIsInDatabaseException extends RuntimeException {
    public UsernameIsInDatabaseException(String message) {
        super(message);
    }

}
