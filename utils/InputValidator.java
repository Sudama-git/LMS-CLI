
public class InputValidator {
    public static void requireNonEmpty(String s, String fieldName) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Please provide a valid " + fieldName + ".");
        }
    }
}
