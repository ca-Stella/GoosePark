package project.data.authentication.exceptions;

/**
 * UserDoesNotExistException
 *
 * Throws a custom exception when the user attempts to log in to an account that does not exist
 *
 * @author
 */

public class UserDoesNotExistException extends RuntimeException {
    public UserDoesNotExistException(String message) {
        super(message);
    }

}
