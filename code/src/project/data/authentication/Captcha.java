package project.data.authentication;

import java.io.File;
import java.util.*;

public class Captcha {

    private Map<String, String> codeMap = Map.of(
            "code/captcha/captcha (1).png","dUBi1",
            "code/captcha/captcha (2).png","jPL3H",
            "code/captcha/captcha (3).png","f1R@S",
            "code/captcha/captcha (4).png","5h1GgS",
            "code/captcha/captcha (5).png","hKC1N");
    private File captchaFile;
    private int attempts;

    private String code;

    protected Captcha(File captchaFile, int attempts){
        this.captchaFile = getRandomCaptcha();
        this.attempts = 0;
        this.code = getCode();
    }

    public File getRandomCaptcha() {
        File folder = new File("code/captcha");

        File[] files = folder.listFiles();

        List<File> imageFiles = new ArrayList<>(Arrays.asList(files));

        Random random = new Random();
        int randomIndex = random.nextInt(imageFiles.size());
        return captchaFile = imageFiles.get(randomIndex);
    }

    public String getCode() {
        return codeMap.get(captchaFile.toString());
    }
}

