package project.data.authentication;

import project.data.authentication.exceptions.CaptchaIncorrectException;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.awt.Color;
import java.awt.Font;

import java.awt.Graphics2D;

/**
 * Captcha2
 *
 * Instance of CAPTCHA test when registering user
 *
 * @ Nick Holt
 */
public class Captcha2 {
    public int attempts;

    public String code;

    public BufferedImage captcha;
    private static final int WIDTH = 500;   // Width of the CAPTCHA image
    private static final int HEIGHT = 200;   // Height of the CAPTCHA image
    private static final String CHARACTERS = "ABCDEFGHJKLMNOPQRSTWXYZabdefghijmnqrty0123456789";  // Possible CAPTCHA characters


    public String getCode() {
        return code;
    }

    public Captcha2(){
        this.attempts = 0;
        this.code = makeCode();
        this.captcha = generateCaptchaImage(this.code);
    }

    private static String makeCode() {
        StringBuilder captchaText = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(CHARACTERS.length());
            captchaText.append(CHARACTERS.charAt(index));
        }
        return captchaText.toString();
    }


    public static BufferedImage generateCaptchaImage(String captchaText){
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        Random random = new Random();

        // Set background color
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Set font style and size
        g.setFont(new Font("Arial", Font.BOLD, 40));


        // Draw lines
        for (int i = 0; i < 10; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.drawLine(random.nextInt(WIDTH), random.nextInt(HEIGHT), random.nextInt(WIDTH), random.nextInt(HEIGHT));
        }

        // Add dots for noise
        for (int i = 0; i < 50; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            int x = random.nextInt(WIDTH);
            int y = random.nextInt(HEIGHT);
            g.fillRect(x, y, 2, 2);
        }

        // Add a "grainy" effect
        for (int i = 0; i < 200; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            int x = random.nextInt(WIDTH);
            int y = random.nextInt(HEIGHT);
            g.drawLine(x, y, x, y);
        }

        // Apply stretching to the text
        for (int i = 0; i < captchaText.length(); i++) {
            double horizontalStretch = 1 + (random.nextDouble() * 0.3); // Stretch between 1x and 1.5x
            double verticalStretch = 1 + (random.nextDouble() * 0.4);  // Stretch between 1x and 1.3x

            // Apply scaling transformation
            g.scale(horizontalStretch, verticalStretch);

            // Random vertical displacement
            int verticalShift = random.nextInt(10) - 5; // Shift each character vertically

            // Color each character
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));

            // Random Rotation
            int rotationAngle = random.nextInt(30) - 15; // Rotation between -15 and 15 degrees
            g.rotate(Math.toRadians(rotationAngle), 30 + (i * 30), HEIGHT / 2);

            // Draw each character
            g.drawString(String.valueOf(captchaText.charAt(i)), 30 + (i * 50), HEIGHT / 2 + verticalShift);

            // Reset transformations (to avoid them applying to the next character)
            g.scale(1 / horizontalStretch, 1 / verticalStretch); // Reset scale to normal
            g.rotate(-Math.toRadians(rotationAngle), 30 + (i * 40), HEIGHT / 2);
        }


        g.dispose();
        // Save image to package
        return image;
    }

    public void regenerateCaptcha(){
        this.code = makeCode();
        this.captcha = generateCaptchaImage(code);
    }


    public boolean verifyInput(String input){
        // Check if input equals captcha
        if (input.equals(code)){
            return true;
        }
        else{
            attempts ++;
        }
        if (attempts>2){
            throw new CaptchaIncorrectException("CAPTCHA failed, aborting account creation");
        }
        return false;
    }
}

