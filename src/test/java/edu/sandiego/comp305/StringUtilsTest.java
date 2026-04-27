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
        assertEquals("ponmlkjihgfedcba", StringUtils.reverseString("abcdefghijklmnop"));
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


