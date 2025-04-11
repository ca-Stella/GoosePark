package project.data.authentication;
import org.mindrot.jbcrypt.BCrypt;


/**
 * PasswordUtility
 *
 * Handles password hashing and verification
 *
 * @ Nick Holt
 */
public class PasswordUtility {
    /**
     * PasswordUtility
     *
     * Handles password hashing and verification
     * @param password the password to be hashed
     * @return hashed password combined with salt
     *
     * @ Nick Holt
     */
    public static String hashPassword(String password){
        String salt = BCrypt.gensalt(12); // Generates salt so two identical passwords are hashed differently
        return BCrypt.hashpw(password, salt);
    }
    /**
     * PasswordUtility
     *
     * Handles password hashing and verification
     * @param password the user input password to verify
     * @return boolean - True if password is correct, false otherwise
     *
     * @ Nick Holt
     */
    public static boolean verifyPassword(String password, String storedHash){
        return BCrypt.checkpw(password, storedHash);
    }
}
