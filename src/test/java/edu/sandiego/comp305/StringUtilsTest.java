package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    @Test
    void reverseSimpleString() {
        assertEquals("cba", StringUtils.reverseString("abc"));
    }

    @Test
    void reverseLongString() {
        final String input = "abcdefghijklmnop";
        final String inputReversed = "ponmlkjihgfedcba";
        assertEquals(inputReversed, StringUtils.reverseString(input));
    }

    @Test
    void reveresEmptyString() {
        assertEquals("", StringUtils.reverseString(""));
    }

    @Test
    void reverseSingleCharacter() {
        assertEquals("a", StringUtils.reverseString("a"));
    }
}


