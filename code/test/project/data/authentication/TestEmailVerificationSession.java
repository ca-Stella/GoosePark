package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.InvalidEmailException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contains tests designed to check if methods in EmailVerificationSession perform as expected
 *
 * @author Jason Duong, Mohammad Hashmi
 */

public class TestEmailVerificationSession {

    /**
     * Tests if EmailVerificationSession.sendEmailOTP() correctly sends an OTP to the provided email
     *
     * @author Jason Duong
     */
    @Test
    public void sendEmailOTPSuccess() {
        User user = RegisterUser.registerAccount("VALIDUSER", "omgverify300@gmail.com", "i_love_water");
        EmailVerificationSession session = new EmailVerificationSession();
        try{
            session.sendEmailOTP(user.getEmail());
            assert true;//Expected to not throw an exception
        } catch (RuntimeException e){
            assert false;//Not expected to catch an exception
        }
    }

    /**
     * Tests if EmailVerificationSession.sendEmailOTP() correctly throws an InvalidEmailException
     *
     * @author Jason Duong
     */
    @Test
    public void sendEmailOTPInvalidEmail() {
        EmailVerificationSession session = new EmailVerificationSession();
        try {
            session.sendEmailOTP("gmail.com");
            assert false;//Expected to throw exception
        } catch (InvalidEmailException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not expected to catch any other exception
        }
    }

    /**
     * Tests if EmailVerificationSession.validateOTP() correctly returns true
     *
     * @author Jason Duong
     */
    @Test
    public void validateOTPReturnsTrue() {
        User user = RegisterUser.registerAccount("germanjoe", "omgverify300@gmail.com", "joe isn't really german");
        EmailVerificationSession session = new EmailVerificationSession();
        try {
            session.sendEmailOTP(user.getEmail());
            String correctOTP = session.getOTP();
            assertTrue(session.validateOTP(correctOTP, "omgverify300@gmail.com"));//validateOTP() should return true because the OTP sent is the one it's looking for
        } catch (RuntimeException e){
            assert false;//Not expected to catch an exception
        }
    }

    /**
     * Tests if EmailVerificationSession.validateOTP() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void validateOTPReturnsFalse() {
        EmailVerificationSession session = new EmailVerificationSession();
        User user = RegisterUser.registerAccount("VALIDUSER", "omgverify300@gmail.com", "i_love_water");
        session.sendEmailOTP(user.getEmail());
        assertFalse(session.validateOTP("gibbyyyyy", "omgverify300@gmail.com"));//Threw in some input that is NOT supposed to be a valid OTP. validate.OTP() expected to return false
    }
}
