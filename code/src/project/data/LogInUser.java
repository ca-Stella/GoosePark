package project.data;

/**
 * LogInUser
 *
 * Handles requests to log into an account
 *
 * @author
 */

public class LogInUser {
    //------CLASS ATTRIBUTES-----
    public boolean loggedIn;//**DEV NOTE** -> Should this not be private?
    public boolean loginLocked;//**DEV NOTE** -> Should this not be private?
    private int numberOfAttempts;
    //--END OF CLASS ATTRIBUTES--

    /**
     * Logs in the user (**DEV NOTE** -> Should this method be static?)
     *
     * @param  email The email a OTP should be sent to
     * @author Person1
     */
    public void login(String username, String password) {
        //code
    }
}
