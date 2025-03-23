package project.data.authentication.exceptions;

/**
 * IsEmailTakenException
 *
 * Throws a custom exception when the user's email is already taken during account registration
 *
 * @author
 */

public class EmailIsTakenException extends RuntimeException {
    public EmailIsTakenException(String message) {
        super(message);
    }

}
