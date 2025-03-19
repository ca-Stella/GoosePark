package project.data.authentication.exceptions;

/**
 * ValidatePasswordException
 *
 * Throws a custom exception when the user's password does not meet formatting the criteria
 *
 * @author
 */

public class ValidatePasswordException extends RuntimeException {
    public ValidatePasswordException(String message) {
        super(message);
    }

}
