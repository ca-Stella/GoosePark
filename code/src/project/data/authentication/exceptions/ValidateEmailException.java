package project.data.authentication.exceptions;

/**
 * ValidateEmailException
 *
 * Throws a custom exception when the user's email does not follow the correct formatting or email cannot be validated (does not exist, etc)
 *
 * @author
 */

public class ValidateEmailException extends RuntimeException {
    public ValidateEmailException(String message) {
        super(message);
    }

}
