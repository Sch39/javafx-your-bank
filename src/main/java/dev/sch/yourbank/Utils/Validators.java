package dev.sch.yourbank.Utils;

public class Validators {
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        return email.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
    }

    public static boolean isNotEmpty(String text){
        return text != null && !text.trim().isEmpty();
    }
}
