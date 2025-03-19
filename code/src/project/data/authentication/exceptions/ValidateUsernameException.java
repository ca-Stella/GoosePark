package project.data.authentication.exceptions;

/**
 * ValidateUsernameException
 *
 * Throws a custom exception when the user's username does not meet formatting specifications
 *
 * @author
 */

public class ValidateUsernameException extends RuntimeException {
    public ValidateUsernameException(String message) {
        super(message);
    }

}
