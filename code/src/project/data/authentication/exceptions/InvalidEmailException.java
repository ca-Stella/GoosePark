package project.data.authentication.exceptions;

/**
 * ValidateEmailException
 *
 * Throws a custom exception when the user's email does not follow the correct formatting or email cannot be validated (does not exist, etc)
 *
 * @author
 */

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String message) {
        super(message);
    }

}
