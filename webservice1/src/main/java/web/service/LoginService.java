package web.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class LoginService {

    // Simulated stored user record
    private static final String VALID_USERNAME = "ahsan";
    private static final String VALID_PASSWORD = "ahsan_pass";
    private static final String VALID_DOB      = "1990-01-15";

    public static boolean login(String username, String password, String dob) {

        // Rule 1: reject null or blank inputs
        if (username == null || username.trim().isEmpty()) return false;
        if (password == null || password.trim().isEmpty()) return false;
        if (dob      == null || dob.trim().isEmpty())      return false;

        // Rule 2: validate date format
        if (!isValidDate(dob)) return false;

        // Rule 3: match all three fields
        return VALID_USERNAME.equals(username)
            && VALID_PASSWORD.equals(password)
            && VALID_DOB.equals(dob);
    }

    /**
     * Checks whether the given string is a valid date in yyyy-MM-dd format.
     */
    static boolean isValidDate(String dob) {
        try {
            LocalDate.parse(dob, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}