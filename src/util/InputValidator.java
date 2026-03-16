package util;

public class InputValidator {

    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Name cannot be empty!");
            return false;
        }
        if (name.trim().length() < 3) {
            System.out.println("❌ Name must be at least 3 characters!");
            return false;
        }
        return true;
    }

    public static boolean isValidId(String id, String prefix) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("❌ ID cannot be empty!");
            return false;
        }
        if (!id.startsWith(prefix)) {
            System.out.println("❌ Invalid ID format! Must start with " + prefix);
            return false;
        }
        return true;
    }

    public static boolean isValidEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            System.out.println("❌ Invalid email address!");
            return false;
        }
        return true;
    }

    public static boolean isValidChoice(int choice, int min, int max) {
        if (choice < min || choice > max) {
            System.out.println("❌ Invalid choice! Enter between " + min + " and " + max);
            return false;
        }
        return true;
    }
}