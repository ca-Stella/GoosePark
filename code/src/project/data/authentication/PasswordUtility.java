package project.data.authentication;
import org.mindrot.jbcrypt.BCrypt;


public class PasswordUtility {
    public static String hashPassword(String password){
        String salt = BCrypt.gensalt(12);
        return BCrypt.hashpw(password, salt);
    }

    public static boolean verifyPassword(String password, String storedHash){
        return BCrypt.checkpw(password, storedHash);
    }
}
