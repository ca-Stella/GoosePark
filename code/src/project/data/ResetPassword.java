package project.data;

/**
 * ResetPassword
 *
 * Handles requests to reset a user's password if it involves third parties (email, etc)
 *
 * @author
 */

public class ResetPassword {
    //------CLASS ATTRIBUTES-----
    public String OTP;//**DEV NOTE** -> Does this need to be public?
    //--END OF CLASS ATTRIBUTES--

    /**
     * Sends a one-time password to the email provided
     *
     * @param  email The email a OTP should be sent to
     * @author Person1
     */
    public void sendEmailOTP(String email) {
        //code
    }

    /**
     * **DEV NOTE** -> SEE DEV NOTE IN METHOD DECLARATION LINE
     *
     * @param  email **DEV NOTE** -> SEE DEV NOTE IN METHOD DECLARATION LINE
     * @return true if OTP provided is correct, false otherwise
     * @author Person1
     */
    public boolean validateOTP(String email) {//**DEV NOTE** -> Should it not be "validateOTP(String email, String OTP)"? How will you validate the OTP?
        return false;
    }
}
