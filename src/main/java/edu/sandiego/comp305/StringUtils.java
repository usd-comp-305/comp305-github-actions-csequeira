package edu.sandiego.comp305;

public class StringUtils {
    private StringUtils() {}

    public static String reverseString(final String input) {
        final StringBuilder reverseInput = new StringBuilder();
        final int indexStart = input.length() - 1;

        for (int i = indexStart; i >= 0; i--) {
            reverseInput.append(input.charAt(i));
        }

        return reverseInput.toString();
    }
}
