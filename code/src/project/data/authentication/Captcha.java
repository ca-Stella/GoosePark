package project.data.authentication;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Captcha {

    private File captchaFile;
    private int attempts;

    private int code;

    protected Captcha(File captchaFile, int attempts){
        this.captchaFile = getRandomCaptcha();
        this.attempts = 0;
    }

    public File getRandomCaptcha() {
        File folder = new File("code/captcha");

        File[] files = folder.listFiles();

        List<File> imageFiles = new ArrayList<>(Arrays.asList(files));

        Random random = new Random();
        int randomIndex = random.nextInt(imageFiles.size());
        return captchaFile = imageFiles.get(randomIndex);
    }

    }
}

