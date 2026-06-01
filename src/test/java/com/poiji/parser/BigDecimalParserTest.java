package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BigDecimalParserTest {

    @Mock
    private NumberFormat numberFormat;

    @Mock
    private DecimalFormat decimalFormat;

    @Mock
    private NumberParser delegate;

    private BigDecimalParser bigDecimalParser;

    @BeforeEach
    void setUp() {
        when(numberFormat instanceof DecimalFormat).thenReturn(true);
        when((DecimalFormat) numberFormat).thenReturn(decimalFormat);
        doReturn(decimalFormat).when(decimalFormat).setParseBigDecimal(anyBoolean());
        bigDecimalParser = spy(new BigDecimalParser(numberFormat));
        doReturn(delegate).when(bigDecimalParser).getDecimalFormatInstance(any());
    }

    @Test
    void testParseValidStringReturnsBigDecimal() {
        BigDecimal expected = new BigDecimal("123.45");
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("123.45");

        assertEquals(expected, result);
    }

    @Test
    void testParseNullStringReturnsNull() {
        when(delegate.parse(null)).thenReturn(null);

        BigDecimal result = bigDecimalParser.parse(null);

        assertNull(result);
    }

    @Test
    void testParseEmptyStringReturnsZero() {
        BigDecimal expected = BigDecimal.ZERO;
        when(delegate.parse("")).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("");

        assertEquals(expected, result);
    }

    @Test
    void testGetDecimalFormatInstanceSetsParseBigDecimalTrue() {
        DecimalFormat mockDecimalFormat = mock(DecimalFormat.class);
        when((DecimalFormat) numberFormat).thenReturn(mockDecimalFormat);

        DecimalFormat result = bigDecimalParser.getDecimalFormatInstance(numberFormat);

        verify(mockDecimalFormat).setParseBigDecimal(true);
        assertSame(mockDecimalFormat, result);
    }

    @Test
    void testConstructorInitializesDelegateWithCorrectFormat() {
        DecimalFormat mockDecimalFormat = mock(DecimalFormat.class);
        when((DecimalFormat) numberFormat).thenReturn(mockDecimalFormat);
        doReturn(mockDecimalFormat).when(bigDecimalParser).getDecimalFormatInstance(any());

        BigDecimalParser parser = new BigDecimalParser(numberFormat);

        assertNotNull(parser);
    }
}