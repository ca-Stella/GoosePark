package project.data.authentication;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class TestPasswordUtility {

    @Test
    void testHashPassword() {
        String password = "PeanutButt3r";

        String hashedPassword = PasswordUtility.hashPassword(password);

        assertNotNull(hashedPassword, "The hashed password should not be null.");
        assertNotEquals(password, hashedPassword, "The hashed password should not be the same as the input password.");
        assertTrue(hashedPassword.startsWith("$2a$"), "The hashed password should start with $2a$ (BCrypt format).");
    }

    @Test
    void testVerifyPasswordCorrect() {

        String password = "securePassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);


        assertTrue(PasswordUtility.verifyPassword(password, hashedPassword), "The password should be verified successfully.");
    }

    @Test
    void testVerifyPasswordIncorrect() {

        String password = "securePassword123";
        String wrongPassword = "wrongPassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);

        assertFalse(PasswordUtility.verifyPassword(wrongPassword, hashedPassword), "The password should not be verified if the input password is incorrect.");
    }

    @Test
    void testSalting() {

        String password = "securePassword123";
        String password2 = "securePassword123";
        String hashedPassword = PasswordUtility.hashPassword(password);
        String hashedPassword2 = PasswordUtility.hashPassword(password2);

        assertNotEquals(hashedPassword, hashedPassword2, "Two of the same passwords should not generate the same hashed password");
    }
}
