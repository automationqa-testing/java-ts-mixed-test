package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    private StringUtils stringUtils;

    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils();
    }

    @Test
    void testCapitalize() {
        assertEquals("Hello", stringUtils.capitalize("hello"));
        assertEquals("Hello", stringUtils.capitalize("HELLO"));
        assertEquals("", stringUtils.capitalize(""));
    }

    @Test
    void testIsPalindrome() {
        assertTrue(stringUtils.isPalindrome("racecar"));
        assertTrue(stringUtils.isPalindrome("A man a plan a canal Panama"));
        assertFalse(stringUtils.isPalindrome("hello"));
    }

    @Test
    void testCountWords() {
        assertEquals(2, stringUtils.countWords("hello world"));
        assertEquals(2, stringUtils.countWords("  hello   world  "));
        assertEquals(0, stringUtils.countWords(""));
    }

    @Test
    void testTruncate() {
        assertEquals("Hello...", stringUtils.truncate("Hello World", 8));
        assertEquals("Hi", stringUtils.truncate("Hi", 10));
    }
}
