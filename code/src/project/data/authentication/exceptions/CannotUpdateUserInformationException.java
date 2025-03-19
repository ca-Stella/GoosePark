package project.data.authentication.exceptions;

/**
 * CannotUpdateUserInformationException
 *
 * Throws a custom exception when the user's information cannot be updated
 *
 * @author
 */

public class CannotUpdateUserInformationException extends RuntimeException {
    public CannotUpdateUserInformationException(String message) {
        super(message);
    }

}
