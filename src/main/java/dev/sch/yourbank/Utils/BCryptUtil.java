package dev.sch.yourbank.Utils;

import org.mindrot.jbcrypt.BCrypt;

public class BCryptUtil {
    private static int saltSize = 12;

    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(saltSize));
    }

    public static boolean checkPassword(String password, String hashedPassword) {
        boolean result = false;
        try {
            result = BCrypt.checkpw(password, hashedPassword);
        }catch (Exception e){
            e.printStackTrace();
        }
        return result;
    }
}
