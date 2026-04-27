package edu.sandiego.comp305;

public class StringUtils {
    public static String reverseString(String input) {
        String reverseInput = "";
        int indexStart = input.length() - 1;

        for (int i = indexStart; i >= 0; i--) {
            reverseInput += input.charAt(i);
        }

        return reverseInput;
    }
}
