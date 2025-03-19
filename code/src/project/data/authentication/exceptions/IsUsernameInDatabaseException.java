package project.data.authentication.exceptions;

/**
 * IsUsernameInDatabaseException
 *
 * Throws a custom exception when the user's username is already taken during account registration or does not exist during account login
 *
 * @author
 */

public class IsUsernameInDatabaseException extends RuntimeException {
    public IsUsernameInDatabaseException(String message) {
        super(message);
    }

}
