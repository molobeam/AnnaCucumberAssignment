package utils;

import java.util.Random;
import java.util.UUID;

public class TestDataGenerator {
    // Generate a random
    private static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL_CHARS = "._-"; // allowed special chars in email username
    private static final Random random = new Random();

    public static String generateFirstName() {
        return generateName(6); // 6-letter first name
    }

    public static String generateLastName() {
        return generateName(6); // 6-letter last name
    }

    private static String generateName(int length) {
        Random random = new Random();
        StringBuilder name = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            name.append(LETTERS.charAt(random.nextInt(LETTERS.length())));
        }
        return name.toString();
    }

    // Generate email username with letters, digits, and special characters
    public static String generateEmailUsername(int length) {
        String allowedChars = LETTERS + DIGITS + SPECIAL_CHARS;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(allowedChars.charAt(random.nextInt(allowedChars.length())));
        }

        // Ensure it starts with a letter (common email rule)
        if (!Character.isLetter(sb.charAt(0))) {
            sb.setCharAt(0, LETTERS.charAt(random.nextInt(LETTERS.length())));
        }

        return sb.toString();
    }

    public static String generateEmail() {
        String username = generateEmailUsername(8); // e.g., 8 characters
        return username + "@gmail.com";
    }

    // Generate strong password
    private static final String PASSWORD_CHARS = LETTERS + DIGITS + "!@#$%^&*()_-+=<>?";
    public static String generatePassword(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(PASSWORD_CHARS.charAt(random.nextInt(PASSWORD_CHARS.length())));
        }
        return sb.toString();
    }
}
