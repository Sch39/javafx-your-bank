package dev.sch.yourbank.Utils;

import java.math.BigDecimal;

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

    public static boolean isGreaterThanZero(BigDecimal value){
        return value.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean isGreaterThanZero(String value){
        return isGreaterThanZero(new BigDecimal(value));
    }
}
