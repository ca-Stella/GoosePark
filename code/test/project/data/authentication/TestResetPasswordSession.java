package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.InvalidEmailException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contains tests designed to check if methods in ResetPasswordSession perform as expected
 *
 * @author Jason Duong
 */

public class TestResetPasswordSession {
    String OTP = "101010";//Set the OTP to a known value


    /**
     * Tests if ResetPasswordSession.sendEmailOTP() correctly sends an OTP to the provided email
     *
     * @author Jason Duong
     */
    @Test
    public void sendEmailOTPSuccess() {
        User user = RegisterUser.registerAccount("VALIDUSER", "omgverify300@gmail.com", "i_love_water");
        ResetPasswordSession session = new ResetPasswordSession();
        try{
            session.sendEmailOTP("omgverify300@gmail.com");
            assert true;//Expected to not throw an exception
        } catch (RuntimeException e){
            assert false;//Not expected to catch an exception
        }
    }

    /**
     * Tests if ResetPasswordSession.sendEmailOTP() correctly throws an InvalidEmailException
     *
     * @author Jason Duong
     */
    @Test
    public void sendEmailOTPInvalidEmail() {
        ResetPasswordSession session = new ResetPasswordSession();
        try {
            session.sendEmailOTP("water.drinker2@gmail.com");
            assert false;//Expected to throw exception
        } catch (InvalidEmailException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not expected to catch any other exception
        }
    }

    /**
     * Tests if ResetPasswordSession.validateOTP() correctly returns true
     *
     * @author Jason Duong
     */
    @Test
    public void validateOTPReturnsTrue() {
        User user = RegisterUser.registerAccount("germanjoe", "omgverify300@gmail.com", "joe isn't really german");
        ResetPasswordSession session = new ResetPasswordSession();
        try {
            session.sendEmailOTP("omgverify300@gmail.com");
            //insert code to find what OTP code was sent (requires database or something idk)
            assertTrue(session.validateOTP("101010", "omgverify300@gmail.com"));//validateOTP() should return true because the OTP sent is the one it's looking for
        } catch (RuntimeException e){
            assert false;//Not expected to catch an exception
        }
    }

    /**
     * Tests if ResetPasswordSession.validateOTP() correctly returns false
     *
     * @author Jason Duong
     */
    @Test
    public void validateOTPReturnsFalse() {
        ResetPasswordSession session = new ResetPasswordSession();
        assertFalse(session.validateOTP("gibbyyyyy", "omgverify300@gmail.com"));//Threw in some input that is NOT supposed to be a valid OTP. validate.OTP() expected to return false
    }
}
