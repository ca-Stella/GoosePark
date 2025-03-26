package project.data.authentication.exceptions;

/**
 * PasswordDoesNotMatchException
 *
 * Throws a custom exception when the user inputs an incorrect password
 *
 * @author
 */

public class PasswordDoesNotMatchException extends RuntimeException {
    public PasswordDoesNotMatchException(String message) {
        super(message);
    }

}
