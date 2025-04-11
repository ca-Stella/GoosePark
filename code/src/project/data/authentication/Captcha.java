package project.data.authentication;

import project.data.authentication.exceptions.CaptchaIncorrectException;

import java.awt.image.BufferedImage;
import java.util.Random;
import java.awt.Color;
import java.awt.Font;

import java.awt.Graphics2D;

/**
 * Captcha
 *
 * Instance of CAPTCHA test when registering user
 *
 * @ Nick Holt
 */
public class Captcha {

    private int attempts; // Records invalid guess attempts

    private String code; // The code that the CAPTCHA displays

    public BufferedImage captcha; // The captcha image as a BufferedImage
    private static final int WIDTH = 500;   // Width of the CAPTCHA image
    private static final int HEIGHT = 200;   // Height of the CAPTCHA image
    private static final String CHARACTERS = "ABCDEFGHJKLMNOPQRSTWXYZabdefghijmnqrty0123456789";  // Possible CAPTCHA characters (excludes hard to differentiate characters)

    /**
     * Creates an instance of CAPCTHA
     *
     * @return CAPTCHA code
     * @ Nick Holt
     */
    public Captcha(){
        this.attempts = 0;  // Attempts are initialized to 0
        this.code = makeCode(); // Code is randomly generated
        this.captcha = generateCaptchaImage(this.code); // Generate the BufferedImage (CAPTCHA)
    }


    /**
     * setter that creates a random CAPTCHA code
     *
     * @return generated CAPTCHA code
     * @ Nick Holt
     */
    private static String makeCode() {
        StringBuilder captchaText = new StringBuilder(); // Creates a new string builder object
        Random random = new Random(); // Creates a new random number generator

        // Uses random instance to select 5 random characters from the CHARACTERS string
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(CHARACTERS.length()); // Gets a random index
            captchaText.append(CHARACTERS.charAt(index)); // Adds character at that index to code
        }
        return captchaText.toString();
    }

    /**
     * Creates a CAPTCHA image given a code
     *
     * @param captchaText code that will be written in the CAPTCHA image
     * @return generated CAPTCHA image
     * @ Nick Holt
     */
    private static BufferedImage generateCaptchaImage(String captchaText){
        // Creates a new RGB image with the set width and height
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics(); // Used for "drawing" on the image
        Random random = new Random(); // Instantiates a random generator

        // Set background color
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Set font style and size
        g.setFont(new Font("Arial", Font.BOLD, 40));


        // Draw random lines
        for (int i = 0; i < 10; i++) { // Draw 10 lines

            // Set the line colour to a random colour
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            // Give the line a random starting point and ending point within the limits of the CAPTCHA image
            g.drawLine(random.nextInt(WIDTH), random.nextInt(HEIGHT), random.nextInt(WIDTH), random.nextInt(HEIGHT));
        }

        // Add dots for noise
        for (int i = 0; i < 50; i++) { // Draw 50 dots
            // Set the dot colour to a random colour
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            // Creates a small rectangle at a random x,y coordinate in CAPTCHA
            g.fillRect(random.nextInt(WIDTH), random.nextInt(HEIGHT), 2, 2);
        }

        // Add a grainy effect
        for (int i = 0; i < 200; i++) { // Draw 50 lines
            // Set the line colour to a random colour
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            // Generate random x,y coordinates
            int x = random.nextInt(WIDTH);
            int y = random.nextInt(HEIGHT);
            // Draw lines that start and end at same coordinates (creates grainy dots)
            g.drawLine(x, y, x, y);
        }

        // Apply transformation to the text, character by character
        for (int i = 0; i < captchaText.length(); i++) {
            double horizontalStretch = 1 + (random.nextDouble() * 0.3); // Stretch between 1x and 1.3x
            double verticalStretch = 1 + (random.nextDouble() * 0.4);  // Stretch between 1x and 1.4x

            // Apply scaling transformation
            g.scale(horizontalStretch, verticalStretch);

            // Random vertical displacement
            int verticalShift = random.nextInt(10) - 5; // Shift each character vertically between -5 or 5 units

            // Color each character with a random colour
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));

            // Give character random rotation
            int rotationAngle = random.nextInt(30) - 15; // Rotation between -15 and 15 degrees
            g.rotate(Math.toRadians(rotationAngle), 30 + (i * 30), HEIGHT / 2); // Apply rotation

            // Draw each character
            g.drawString(String.valueOf(captchaText.charAt(i)), 30 + (i * 50), HEIGHT / 2 + verticalShift);

            // Reset transformations (to avoid them applying to the next character)
            g.scale(1 / horizontalStretch, 1 / verticalStretch); // Reset scale to normal
            g.rotate(-Math.toRadians(rotationAngle), 30 + (i * 40), HEIGHT / 2); // Reset rotations
        }

        g.dispose();

        return image;
    }

    /**
     * Regenerates CAPTCHA code and image in case of legibility issues
     *
     * @ Nick Holt
     */
    public void regenerateCaptcha(){
        this.code = makeCode();
        this.captcha = generateCaptchaImage(code);
    }


    /**
     * Regenerates CAPTCHA code and image in case of legibility issues
     *
     *
     * @param input the guessed string by the user
     * @throws CaptchaIncorrectException if attempts exceeds 3
     * @ Nick Holt
     */
    public boolean verifyInput(String input) throws CaptchaIncorrectException{
        // Check if input equals the code used to generate the CAPTCHA
        if (input.equals(code)){
            return true; // If so return true
        }
        else{
            attempts ++; // If guess is wrong increase attempts
        }
        if (attempts>2){ // If attempted 3 times, throw CaptchaIncorrectException
            throw new CaptchaIncorrectException("CAPTCHA failed, aborting account creation");
        }
        return false; // Return true if incorrectly guessed
    }
}

