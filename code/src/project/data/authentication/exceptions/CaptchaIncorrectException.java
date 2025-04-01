package project.data.authentication.exceptions;
/**
 * CaptchaIncorrectException
 *
 * Throws a custom exception when the user's incorrectly guesses Captcha more than 3 times
 *
 * @author
 */
public class CaptchaIncorrectException extends RuntimeException {
    public CaptchaIncorrectException(String message) {
        super(message);
    }
}
