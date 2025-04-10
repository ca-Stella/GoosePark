package project.data.authentication;

import org.junit.jupiter.api.AfterEach;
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

    User user1 = null;
    User user2 = null;

    /**
     * Removes the test users added after each unit test
     *
     * @author Jason Duong
     */
    @AfterEach
    public void clearUser() {
        if (user1 != null){//If user1 has been added to the DB
            Database.deleteUserFromDB(user1.getUserID());//Deletes one of the newly added test users
            user1 = null;
        }
        if (user2 != null){//If user2 has been added to the DB
            Database.deleteUserFromDB(user2.getUserID());//Deletes one of the other newly added test users
            user2 = null;
        }
    }



    /**
     * Tests if EmailVerificationSession.sendEmailOTP() correctly sends an OTP to the provided email
     *
     * @author Jason Duong
     */
    @Test
    public void sendEmailOTPSuccess() {
        user1 = RegisterUser.registerAccount("emailTest", "emailTest@example.com", "i_love_water!");
        EmailVerificationSession session = new EmailVerificationSession();
        try{
            session.sendEmailOTP(user1.getEmail());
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
        user1 = RegisterUser.registerAccount("validateOTP", "validateTest@gmail.com", "password!!");
        EmailVerificationSession session = new EmailVerificationSession();
        try {
            session.sendEmailOTP(user1.getEmail());
            String correctOTP = session.getOTP();
            assertTrue(session.validateOTP(correctOTP, "validateTest@gmail.com"));//validateOTP() should return true because the OTP sent is the one it's looking for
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
        user2 = RegisterUser.registerAccount("badValidate", "badValidate@test.com", "invalid!!");
        session.sendEmailOTP(user2.getEmail());
        assertFalse(session.validateOTP("gibbyyyyy", "badValidate@test.com"));//Threw in some input that is NOT supposed to be a valid OTP. validate.OTP() expected to return false
    }
}
