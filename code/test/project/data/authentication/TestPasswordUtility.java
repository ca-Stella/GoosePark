package project.data.authentication;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Contains tests designed to check if methods in PasswordUtility perform as expected
 *
 * @author Nick Holt
 */
public class TestPasswordUtility {

    /**
     * Tests that hashedPassword method returns a hashed password that is not null and does not equal the original password
     *
     * @author Nick Holt
     */
    @Test
    void testHashPassword() {
        String password = "PeanutButt3r";

        String hashedPassword = PasswordUtility.hashPassword(password);

        assertNotNull(hashedPassword, "The hashed password should not be null.");
        assertNotEquals(password, hashedPassword, "The hashed password should not be the same as the input password.");
    }
    /**
     * Tests that hashedPassword method returns a hashed password that follows BCrypt format
     *
     * @author Nick Holt
     */
    @Test
    void testBCryptFormat(){
        String password = "PeanutButt3r";
        String hashedPassword = PasswordUtility.hashPassword(password);
        assertTrue(hashedPassword.startsWith("$2a$"));
    }

    /**
     * Tests that verifyPassword method returns true when matching password and hash is input
     *
     * @author Nick Holt
     */
    @Test
    void testVerifyPasswordCorrect() {

        String password = "securePassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);


        assertTrue(PasswordUtility.verifyPassword(password, hashedPassword));
    }

    /**
     * Tests that verifyPassword method returns false when a non-matching password and hash is input
     *
     * @author Nick Holt
     */
    @Test
    void testVerifyPasswordIncorrect() {

        String password = "securePassword123";
        String wrongPassword = "wrongPassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);

        assertFalse(PasswordUtility.verifyPassword(wrongPassword, hashedPassword));
    }

    /**
     * Tests that the hashing method correctly implements salting (two identical passwords result in different stored has)
     *
     * @author Nick Holt
     */
    @Test
    void testSalting() {

        String password = "securePassword123";
        String password2 = "securePassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);
        String hashedPassword2 = PasswordUtility.hashPassword(password2);

        assertNotEquals(hashedPassword, hashedPassword2);
    }
}
