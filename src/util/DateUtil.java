package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {
    private static final String FORMAT = "yyyy-MM-dd";

    // Validate date format
    public static boolean isValidDate(String date) {
        try {
            LocalDate.parse(date, DateTimeFormatter.ofPattern(FORMAT));
            return true;
        } catch (DateTimeParseException e) {
            System.out.println("❌ Invalid date! Use format: yyyy-MM-dd (e.g. 2026-06-30)");
            return false;
        }
    }

    // Check if date is in future
    public static boolean isFutureDate(String date) {
        LocalDate parsed = LocalDate.parse(date);
        if (parsed.isBefore(LocalDate.now())) {
            System.out.println("❌ Due date must be a future date!");
            return false;
        }
        return true;
    }

    // Get today's date as String
    public static String today() {
        return LocalDate.now().toString();
    }
}