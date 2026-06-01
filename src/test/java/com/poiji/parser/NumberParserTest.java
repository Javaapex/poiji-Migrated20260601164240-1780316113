```java
package com.poiji.parser;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.NumberFormat;
import java.text.ParseException;
import java.text.ParsePosition;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NumberParserTest {

    @Mock
    private NumberFormat numberFormat;

    @InjectMocks
    private NumberParser numberParser;

    @BeforeEach
    void setup() {
        when(numberFormat.parse(anyString(), any(ParsePosition.class))).thenReturn(1.0);
    }

    @Test
    void testParseValidNumber() {
        // Arrange
        String value = "123.45";

        // Act
        Number result = numberParser.parse(value);

        // Assert
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(123.45);
    }

    @Test
    void testParseBlankValue() {
        // Arrange
        String value = "";

        // Act and Assert
        assertThatThrownBy(() -> numberParser.parse(value)).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void testParseNullValue() {
        // Arrange
        String value = null;

        // Act and Assert
        assertThatThrownBy(() -> numberParser.parse(value)).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void testParseInvalidNumber() {
        // Arrange
        String value = "abc";

        // Act and Assert
        assertThatThrownBy(() -> numberParser.parse(value)).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void testParseNumberFormat() {
        // Arrange
        NumberFormat customFormat = new java.text.DecimalFormat("#,##0.00");
        NumberParser parser = new NumberParser(customFormat);

        // Act
        Number result = parser.parse("123.45");

        // Assert
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(123.45);
    }
}
```