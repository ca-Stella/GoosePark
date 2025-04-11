package project.data.authentication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.CaptchaIncorrectException;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestCaptcha
 *
 * Test Captcha methods
 *
 * @ Nick Holt
 */
public class TestCaptcha {
    private Captcha captcha;
    private Captcha captcha2;

    /**
     * Creates two random CAPTCHAS for testing before each test
     *
     * @ Nick Holt
     */
    @BeforeEach
    void setUp() {
        captcha = new Captcha();
        captcha2 = new Captcha();
    }
    /**
     * Test that the code used to generate the CAPTCHA uses the correct letters
     *
     * @ Nick Holt
     */
    @Test
    void testNotCodeString()
    {
        String code = getPrivateCode(captcha);
        assert code.matches("^[ABCDEFGHJKLMNOPQRSTWXYZabdefghijmnqrty0123456789]*$"); // regex only accepted letters
    }
    /**
     * Test that the code used to generate the CAPTCHA is 5 letters
     *
     * @ Nick Holt
     */
    @Test
    void testCodeLength(){
        String code = getPrivateCode(captcha);
        if (code.length() != 5){ // Checks that code is 5 letters long
            System.out.println(code.length());
            assert false;
        }else{
            assert true;
        }
    }
    /**
     * Tests that randomly generated codes are unique
     *
     * @ Nick Holt
     */

    @Test
    void testCodeUnique(){
        String code = getPrivateCode(captcha);
        String code2 = getPrivateCode(captcha2);
        assertNotEquals(code,code2); // Checks that two randomly generated codes are not identical
    }

    /**
     * Tests that generated CAPTCHA generated is not null
     *
     * @ Nick Holt
     */
    @Test
    void testCaptchaImageGenerationNotNull(){
        assertNotNull(captcha.captcha);
    }

    /**
     * Tests that generated CAPTCHA is unique each time
     *
     * @ Nick Holt
     */
    @Test
    void testCaptchaImageUnequal(){
        BufferedImage image1 = captcha.captcha;
        BufferedImage image2 = captcha2.captcha;
        // Iterates through the image width and height looking for at least one different pixel
        for (int x = 0; x < image1.getWidth(); x++) {
            for (int y = 0; y < image1.getHeight(); y++) {
                if (image1.getRGB(x, y) != image2.getRGB(x, y)) {
                    assert true;
                    return;
                }
            }
        }

        assert false;
    }
    /**
     * Tests that generated CAPTCHA is not just white
     *
     * @ Nick Holt
     */
    @Test
    public void testCaptchaImageHasContent() {
        BufferedImage image = captcha.captcha;

        boolean hasNonWhitePixel = false; // Boolean that tracks if there is a non-white pixel
        int whiteRGB = Color.WHITE.getRGB(); // Get white RGB
        // Iterates through the image width and height looking for at least one pixel where the RGB values are not white
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                if (image.getRGB(x, y) != whiteRGB) {
                    hasNonWhitePixel = true; // When a white pixel is found, break and set flag to true
                    break;
                }
            }
            if (hasNonWhitePixel) break; // When a white pixel is found, break
        }

        assertTrue(hasNonWhitePixel); // Assert that the hasNonWhitePixel flag is true
    }

    /**
     * Tests that CAPTCHA verification returns true for correct user input
     *
     * @ Nick Holt
     */
    @Test
    public void testVerifyInputCorrect(){
        assertTrue(captcha.verifyInput(getPrivateCode(captcha))); // Gets the code to send use as input
    }
    /**
     * Tests that CAPTCHA verification returns false for incorrect user input
     *
     * @ Nick Holt
     */
    @Test
    public void testVerifyInputIncorrect(){
        assertFalse(captcha.verifyInput("x")); // since the code is always 5 letters, "x" should always return false
    }
    /**
     * Tests that CAPTCHA verification throws CaptchaIncorrectException for incorrect user input 3 times
     *
     * @ Nick Holt
     */
    @Test
    public void testVerifyInputFail(){
        // Guess "x" (an always wrong code) three times
        try {
            for (int i = 0; i < 3; i++) {
                captcha.verifyInput("x");
            }
            assert false; // Asserts false if no exception caught
        }catch (CaptchaIncorrectException e){ // If the correct exception is thrown, assert true
            assert true;
        }
    }

    /**
     * Tests that regenerateCaptcha creates a new code, and a new CAPTCHA image
     *
     * @ Nick Holt
     */
    @Test
    public void regenerateCaptcha(){
        // Save the original code and the original BufferedImage CAPTCHA
        String oldCode = getPrivateCode(captcha);
        BufferedImage oldImage = captcha.captcha;
        captcha.regenerateCaptcha(); // Regenerate the instance of captcha
        // Save the new code and the new BufferedImage CAPTCHA
        String newCode = getPrivateCode(captcha);
        BufferedImage newImage = captcha.captcha;
        boolean difImage = false; // Set difImage flag to false
        boolean difText = false; // Set difText flag to false
        // Loop through the width and height of CAPTCHA images and check for at least one different pixel
        outerLoop:
        for (int x = 0; x < oldImage.getWidth(); x++) {
            for (int y = 0; y < oldImage.getHeight(); y++) {
                if (oldImage.getRGB(x, y) != newImage.getRGB(x, y)) { // If a different pixel is found
                    difImage = true; // Set difImage flag to true and break loop
                    break outerLoop;
                }
            }
        }


        if (!oldCode.equals(newCode)) // Check if the CAPTCHA code is different
            difText = true; //  If so, update difText flag to true

        assertTrue(difImage&&difText); // Assert that the code and image are different by checking flags

    }
    /**
     * Helper method to get the private "code" field as it is needed to test verify and other essential functions
     *
     * @ Nick Holt
     */
    private String getPrivateCode(Captcha captchaInstance) {
        try {
            // Tries to get declared field "code" and set it accessible for testing purposes
            var field = Captcha.class.getDeclaredField("code");
            field.setAccessible(true);
            // Return the contents of the "code" field
            return (String) field.get(captchaInstance);
        } catch (Exception e) {
            return null; // If exception caught (failure to access the filed) return null.
        }
    }
}
