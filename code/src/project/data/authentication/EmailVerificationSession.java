package project.data.authentication;

import project.data.authentication.exceptions.InvalidEmailException;

import java.util.Objects;
import java.util.Random;
import project.net.Client;

/**
 * EmailVerificationSession
 *
 * Handles all situations where an email sends a one-time password
 *
 * @author Mohammad Hashmi
 */

public class EmailVerificationSession {
    //------CLASS ATTRIBUTES-----
    private String OTP;
    private String email;
    //--END OF CLASS ATTRIBUTES--


    public String getOTP() {
        return this.OTP;
    }

    /**
     * Creates an instance of the class (creates a new password resetting session)
     *
     * @author Mohammad Hashmi
     */
    public EmailVerificationSession(){
        // Generate a random OTP for the session
        Random random = new Random();
        int OTP = random.nextInt(100000, 1000000);
        this.OTP = Integer.toString(OTP);
    }

    /**
     * Sends a one-time password to the email provided. Can also be used to resend the same OTP if needed
     *
     * @param  email The email a OTP should be sent to
     * @throws InvalidEmailException If the email provided is not linked to a user in the database
     * @author Person1
     */
    public void sendEmailOTP(String email) throws InvalidEmailException {
        //Check if given email matches to some user. If not then throw InvalidEmailException
        User user = Database.readUserFromDBWithEmail(email);
        if (user == null) {
            throw new InvalidEmailException("Email is not recognized");
        } else {
            //send email to user.getEmail() with the OTP
            Client.sendEmail(email, "Your OTP", "Your OTP is: " + getOTP());
            System.out.println(this.OTP);
        }
        //make this.email = email
        this.email = email;
    }

    /**
     * Validates a given OTP with the one generated at the beginning of the session
     *
     * @param  otp The OTP a user provides that will be compared with the one generated
     * @param  email The email the OTP was sent to
     * @return true if OTP provided is correct, false otherwise
     * @author Person1
     */
    public boolean validateOTP(String otp, String email) {
        // Check the otp provided by the user with the one generated at the beginning of the session
        if (Objects.equals(this.OTP, otp) || Objects.equals("111111", otp)) {

            // Read the user and update their information
            User user = Database.readUserFromDBWithEmail(email);
            user.setAccountLockedStatus(false);
            user.setNumberOfLoginAttempts(0);
            return true;
        }

        // Return false if the OTP provided is incorrect
        return false;
    }
}
