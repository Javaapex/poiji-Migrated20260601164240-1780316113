package com.poiji.parser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BooleanParserTest {

    private final BooleanParser booleanParser = new BooleanParser();

    @Test
    void parse_shouldReturnTrueForTrueIgnoreCase() {
        assertTrue(booleanParser.parse("true"));
        assertTrue(booleanParser.parse("TRUE"));
        assertTrue(booleanParser.parse("TrUe"));
    }

    @Test
    void parse_shouldReturnFalseForFalseIgnoreCase() {
        assertFalse(booleanParser.parse("false"));
        assertFalse(booleanParser.parse("FALSE"));
        assertFalse(booleanParser.parse("FaLsE"));
    }

    @Test
    void parse_shouldReturnTrueForOne() {
        assertTrue(booleanParser.parse("1"));
        assertTrue(booleanParser.parse(" 1 "));
    }

    @Test
    void parse_shouldReturnFalseForZero() {
        assertFalse(booleanParser.parse("0"));
        assertFalse(booleanParser.parse(" 0 "));
    }

    @Test
    void parse_shouldThrowExceptionForInvalidValue() {
        assertThrows(BooleanParser.BooleanParseException.class, () -> booleanParser.parse("maybe"));
        assertThrows(BooleanParser.BooleanParseException.class, () -> booleanParser.parse(""));
        assertThrows(BooleanParser.BooleanParseException.class, () -> booleanParser.parse("2"));
    }

    @Test
    void parse_shouldHandleWhitespaceAroundValues() {
        assertTrue(booleanParser.parse(" true "));
        assertFalse(booleanParser.parse(" false "));
        assertTrue(booleanParser.parse(" 1 "));
        assertFalse(booleanParser.parse(" 0 "));
    }

    @Test
    void parse_shouldThrowExceptionWithCorrectMessage() {
        BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> booleanParser.parse("invalid")
        );
        assertEquals("Can't parse value to Boolean: invalid", exception.getMessage());
    }
}