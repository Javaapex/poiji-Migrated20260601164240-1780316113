package com.poiji.config;

import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import com.poiji.parser.BooleanParser;
import com.poiji.parser.Parsers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DefaultCastingTest {

    @Mock
    private PoijiOptions options;

    private DefaultCasting defaultCasting;

    @BeforeEach
    void setUp() {
        defaultCasting = new DefaultCasting(true);
    }

    @Test
    void testPrimitiveBooleanValue_ValidInput_ReturnsTrue() {
        String input = "true";
        boolean result = defaultCasting.primitiveBooleanValue(input, "sheet", 1, 1);
        assertTrue(result);
    }

    @Test
    void testPrimitiveBooleanValue_InvalidInput_ReturnsFalse() {
        String input = "invalid";
        boolean result = defaultCasting.primitiveBooleanValue(input, "sheet", 1, 1);
        assertFalse(result);
    }

    @Test
    void testBooleanValue_ValidInput_ReturnsTrue() {
        when(options.preferNullOverDefault()).thenReturn(false);
        String input = "true";
        Boolean result = defaultCasting.booleanValue(input, "sheet", 1, 1, options);
        assertTrue(result);
    }

    @Test
    void testBooleanValue_InvalidInputAndPreferNull_ReturnsNull() {
        when(options.preferNullOverDefault()).thenReturn(true);
        String input = "invalid";
        Boolean result = defaultCasting.booleanValue(input, "sheet", 1, 1, options);
        assertNull(result);
    }

    @Test
    void testPrimitiveIntegerValue_ValidInput_ReturnsInteger() {
        String input = "42";
        int result = defaultCasting.primitiveIntegerValue(input, "sheet", 1, 1);
        assertEquals(42, result);
    }

    @Test
    void testPrimitiveIntegerValue_InvalidInput_ReturnsZero() {
        String input = "invalid";
        int result = defaultCasting.primitiveIntegerValue(input, "sheet", 1, 1);
        assertEquals(0, result);
    }

    @Test
    void testIntegerValue_ValidInput_ReturnsInteger() {
        when(options.preferNullOverDefault()).thenReturn(false);
        String input = "42";
        Integer result = defaultCasting.integerValue(input, "sheet", 1, 1, options);
        assertEquals(42, result);
    }

    @Test
    void testIntegerValue_InvalidInputAndPreferNull_ReturnsNull() {
        when(options.preferNullOverDefault()).thenReturn(true);
        String input = "invalid";
        Integer result = defaultCasting.integerValue(input, "sheet", 1, 1, options);
        assertNull(result);
    }

    @Test
    void testPrimitiveLongValue_ValidInput_ReturnsLong() {
        String input = "42L";
        long result = defaultCasting.primitiveLongValue(input, "sheet", 1, 1);
        assertEquals(42L, result);
    }

    @Test
    void testPrimitiveLongValue_InvalidInput_ReturnsZero() {
        String input = "invalid";
        long result = defaultCasting.primitiveLongValue(input, "sheet", 1, 1);
        assertEquals(0L, result);
    }

    @Test
    void testLongValue_ValidInput_ReturnsLong() {
        when(options.preferNullOverDefault()).thenReturn(false);
        String input = "42L";
        Long result = defaultCasting.longValue(input, "sheet", 1, 1, options);
        assertEquals(42L, result);
    }

    @Test
    void testLongValue_InvalidInputAndPreferNull_ReturnsNull() {
        when(options.preferNullOverDefault()).thenReturn(true);
        String input = "invalid";
        Long result = defaultCasting.longValue(input, "sheet", 1, 1, options);
        assertNull(result);
    }

    @Test
    void testPrimitiveDoubleValue_ValidInput_ReturnsDouble() {
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "42.5";
        double result = defaultCasting.primitiveDoubleValue(input, "sheet", 1, 1, options);
        assertEquals(42.5, result, 0.0);
    }

    @Test
    void testPrimitiveDoubleValue_InvalidInput_ReturnsZero() {
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "invalid";
        double result = defaultCasting.primitiveDoubleValue(input, "sheet", 1, 1, options);
        assertEquals(0.0, result, 0.0);
    }

    @Test
    void testDoubleValue_ValidInput_ReturnsDouble() {
        when(options.preferNullOverDefault()).thenReturn(false);
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "42.5";
        Double result = defaultCasting.doubleValue(input, "sheet", 1, 1, options);
        assertEquals(42.5, result, 0.0);
    }

    @Test
    void testDoubleValue_InvalidInputAndPreferNull_ReturnsNull() {
        when(options.preferNullOverDefault()).thenReturn(true);
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "invalid";
        Double result = defaultCasting.doubleValue(input, "sheet", 1, 1, options);
        assertNull(result);
    }

    @Test
    void testPrimitiveFloatValue_ValidInput_ReturnsFloat() {
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "42.5f";
        float result = defaultCasting.primitiveFloatValue(input, "sheet", 1, 1, options);
        assertEquals(42.5f, result, 0.0f);
    }

    @Test
    void testPrimitiveFloatValue_InvalidInput_ReturnsZero() {
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "invalid";
        float result = defaultCasting.primitiveFloatValue(input, "sheet", 1, 1, options);
        assertEquals(0.0f, result, 0.0f);
    }

    @Test
    void testFloatValue_ValidInput_ReturnsFloat() {
        when(options.preferNullOverDefault()).thenReturn(false);
        when(options.getLocale()).thenReturn(Locale.getDefault());
        String input = "42.5f";
        Float result = defaultCasting.floatValue(input, "sheet", 1, 1, options);
        assertEquals(42.5f, result, 0.0f);
    }

    @Test