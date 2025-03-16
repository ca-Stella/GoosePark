package project.data.authentication;

/**
 * ResetPasswordSession
 *
 * Handles password resetting via a one-time password
 *
 * @author
 */

public class ResetPasswordSession {
    //------CLASS ATTRIBUTES-----
    private String OTP;
    private String email;
    //--END OF CLASS ATTRIBUTES--

    /**
     * Creates an instance of the class (creates a new password resetting session)
     *
     * @author Person1
     */
    public ResetPasswordSession(){
        //Randomly generate a new OTP
    }

    /**
     * Sends a one-time password to the email provided. Can also be used to resend the same OTP if needed
     *
     * @param  email The email a OTP should be sent to
     * @author Person1
     */
    public void sendEmailOTP(String email) {
        //send a OTP to the email provided
        //make this.email = email
    }

    /**
     * Validates a given OTP with the one generated at the beginning of the session
     *
     * @param  otp The OTP a user provides that will be compared with the one generated
     * @return true if OTP provided is correct, false otherwise
     * @author Person1
     */
    public boolean validateOTP(String otp) {
        //if this.OTP == otp then
        //  get User object based on email provided (database search)
        //  user.setAccountLockedStatus(false) //Unlocks acc
        //  user.setNumberOfLoginAttempts(0)  //reset number of login attempts
        return false;
    }
}
