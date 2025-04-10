package project.data.authentication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.CaptchaIncorrectException;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class TestCaptcha2 {
    private Captcha2 captcha;
    private Captcha2 captcha2;
    @BeforeEach
    void setUp() {
        captcha = new Captcha2();
        captcha2 = new Captcha2();
    }
    @Test
    void testGetCode(){
        String code = captcha.getCode();
        String code2 = captcha2.getCode();
        assertNotNull(code);
        assertNotEquals(code,code2);
        if (code.length() != 5){
            assert true;
        }
        if(!code.matches("^[ABCDEFGHIJKLMNOPQRSTUVWXYZabdefghijmnqrty0123456789]*$")){
            assert false;
        }
        assert true;
    }

    @Test
    void testCaptchaImageGenerationNotNull(){
        BufferedImage image = Captcha2.generateCaptchaImage("test2");
        assertNotNull(image);
    }
    @Test
    void testCaptchaImageUnequal(){
        String text = "t3st5";
        BufferedImage image1 = Captcha2.generateCaptchaImage(text);
        BufferedImage image2 = Captcha2.generateCaptchaImage(text);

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
    @Test
    public void testCaptchaImageHasContent() {
        String captchaText = "TEST";
        BufferedImage image = Captcha2.generateCaptchaImage(captchaText);

        boolean hasNonWhitePixel = false;
        int whiteRGB = Color.WHITE.getRGB();

        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                if (image.getRGB(x, y) != whiteRGB) {
                    hasNonWhitePixel = true;
                    break;
                }
            }
            if (hasNonWhitePixel) break;
        }

        assertTrue(hasNonWhitePixel);
    }
    @Test
    public void testVerifyInputCorrect(){
        assertTrue(captcha.verifyInput(captcha.getCode()));
    }
    @Test
    public void testVerifyInputFail(){
        String guess = captcha.getCode().concat("x");
        try {
            for (int i = 0; i < 3; i++) {
                captcha.verifyInput(guess);
            }
        }catch (CaptchaIncorrectException e){
            assert true;
        }
    }
    @Test
    public void regenerateCaptcha(){
        String oldCode = captcha.getCode();
        BufferedImage oldImage = captcha.captcha;
        captcha.regenerateCaptcha();
        String newCode = captcha.getCode();
        BufferedImage newImage = captcha.captcha;
        boolean difImage = false;
        boolean difText = false;
        outerLoop:
        for (int x = 0; x < oldImage.getWidth(); x++) {
            for (int y = 0; y < oldImage.getHeight(); y++) {
                if (oldImage.getRGB(x, y) != newImage.getRGB(x, y)) {
                    difImage = true;
                    break outerLoop;
                }
            }
        }


        if (!oldCode.equals(newCode))

            difText = true;

        assertTrue(difImage&&difText);

    }
}
