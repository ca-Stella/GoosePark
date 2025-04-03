package project.data.authentication;

import project.data.authentication.exceptions.CaptchaIncorrectException;

import java.io.File;
import java.util.*;

/**
 * Captcha
 *
 * Instance of CAPTCHA test when registering user
 *
 * @ Nick Holt
 */
public class Captcha {

    private Map<String, String> codeMap = Map.of(
            "code\\captcha\\captcha (1).png","dUBi1",
            "code\\captcha\\captcha (2).png","jPL3H",
            "code\\captcha\\captcha (3).png","f1R@S",
            "code\\captcha\\captcha (4).png","5h1GgS",
            "code\\captcha\\captcha (5).png","hKC1N");
    private File captchaFile;
    private int attempts;

    private String code;


    public File getCaptchaFile() {
        return captchaFile;
    }

    public int getAttempts() {
        return attempts;
    }

    public Captcha(){
        this.captchaFile = getRandomCaptcha();
        this.attempts = 0;
        this.code = getCode();
    }
    /**
     * gets a random CAPTCHA image from directory
     *
     * @return a File that references a CAPTCHA image
     * @author Nick Holt
     */
    public File getRandomCaptcha() {
        File folder = new File("code/captcha");

        File[] files = folder.listFiles();

        List<File> imageFiles = new ArrayList<>(Arrays.asList(files));

        Random random = new Random();
        int randomIndex = random.nextInt(imageFiles.size());
        return imageFiles.get(randomIndex);
    }
    /**
     * gets the code associated with the random CAPTCHA image selected
     *
     * @return String that is the code shown in the CAPTCHA
     * @author Nick Holt
     */
    public String getCode() {
        return codeMap.get(captchaFile.toString());
    }

    public boolean verify_input(String input){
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

