package project.data.authentication;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import project.data.authentication.exceptions.CaptchaIncorrectException;
//
//import java.io.File;
//
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.Test;
//
public class TestCaptcha {
//    private Captcha captcha;
//    @BeforeEach
//    void setUp() {
//        captcha = new Captcha();
//    }
//    @Test
//    void testCaptchaFile() {
//        assertNotNull(captcha.getCaptchaFile(), "Captcha file should not be null");
//
//    }
//    @Test
//    void testCaptchaFileExists() {
//        File captchaFile = captcha.getCaptchaFile();
//        assertTrue(captchaFile.exists(), "Captcha file should exist");
//    }
//    @Test
//    void testGetCodeReturnsCorrectCode() {
//        File captchaFile = new File("code/captcha/captcha (1).png");
//        String code = switch (captchaFile.toString()) {
//            case "code/captcha/captcha (1).png" -> "dUBi1";
//            case "code/captcha/captcha (2).png" -> "jPL3H";
//            case "code/captcha/captcha (3).png" -> "f1R@S";
//            case "code/captcha/captcha (4).png" -> "5h1GgS";
//            case "code/captcha/captcha (5).png" -> "hKC1N";
//            default -> null;
//        };
//
//        // Get the code associated with that file
//        String expectedCode = captcha.getCode();
//
//        // Ensure that the correct code is returned based on the CAPTCHA file
//        assertNotNull(expectedCode, "Expected CAPTCHA code should not be null");
//
//        // Ensure the code corresponds to the file
//        assertEquals(code, expectedCode, "Captcha code should match");
//    }
//    @Test
//    void testVerifyInputCorrect() {
//        // Simulate user input with the correct CAPTCHA code
//        String correctInput = captcha.getCode();
//        assertTrue(captcha.verify_input(correctInput), "Captcha input should be correct");
//    }
//
//    @Test
//    void testVerifyInputIncorrect() {
//        // Simulate user input with an incorrect CAPTCHA code
//        String incorrectInput = "wrongCode";
//
//        // First incorrect attempt
//        assertFalse(captcha.verify_input(incorrectInput), "Captcha input should be incorrect on the first attempt");
//
//        // Second incorrect attempt
//        assertFalse(captcha.verify_input(incorrectInput), "Captcha input should be incorrect on the second attempt");
//
//        // Third incorrect attempt should throw CaptchaIncorrectException
//        CaptchaIncorrectException exception = assertThrows(CaptchaIncorrectException.class, () -> {
//            captcha.verify_input(incorrectInput);
//        });
//
//        assertEquals("CAPTCHA failed, aborting account creation", exception.getMessage(), "Exception message should match expected message");
//    }
//    @Test
//    void testAttemptsIncrementCorrectly() {
//        // Simulate incorrect CAPTCHA attempts and check if the attempts are incremented
//        String incorrectInput = "wrongCode";
//
//        captcha.verify_input(incorrectInput);
//        assertEquals(1, captcha.getAttempts(), "Attempts should be 1 after one incorrect input");
//
//        captcha.verify_input(incorrectInput);
//        assertEquals(2, captcha.getAttempts(), "Attempts should be 2 after two incorrect inputs");
//    }
}
