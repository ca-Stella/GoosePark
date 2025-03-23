package project.data.authentication.exceptions;

/**
 * ValidatePasswordException
 *
 * Throws a custom exception when the user's password does not meet formatting the criteria
 *
 * @author
 */

public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException(String message) {
        super(message);
    }

}
