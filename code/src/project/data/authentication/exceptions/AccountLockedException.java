package project.data.authentication.exceptions;

/**
 * AccountLockedException
 *
 * Throws a custom exception when the user attempts to log in to an account but the account is locked
 *
 * @author
 */

public class AccountLockedException extends RuntimeException {
    public AccountLockedException(String message) {
        super(message);
    }
}
