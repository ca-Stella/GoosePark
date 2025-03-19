package project.data.authentication.exceptions;

/**
 * NotLoggedInException
 *
 * Throws a custom exception when the user attempts an action while not logged in
 *
 * @author
 */

public class NotLoggedInException extends RuntimeException {
    public NotLoggedInException(String message) {
        super(message);
    }

}
