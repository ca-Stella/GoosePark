package project.data.authentication.exceptions;

/**
 * IsEmailTakenException
 *
 * Throws a custom exception when the user's email is already taken during account registration
 *
 * @author
 */

public class IsEmailTakenException extends RuntimeException {
    public IsEmailTakenException(String message) {
        super(message);
    }

}
