package project.data.authentication.exceptions;

/**
 * ValidateUsernameException
 *
 * Throws a custom exception when the user's username does not meet formatting specifications
 *
 * @author
 */

public class InvalidUsernameException extends RuntimeException {
    public InvalidUsernameException(String message) {
        super(message);
    }

}
