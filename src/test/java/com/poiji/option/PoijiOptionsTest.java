```java
package com.poiji.option;

import com.poiji.bind.mapping.PoijiLogCellFormat;
import com.poiji.bind.mapping.PoijiNumberFormat;
import com.poiji.config.Casting;
import com.poiji.config.DefaultCasting;
import com.poiji.config.DefaultFormatting;
import com.poiji.config.Formatting;
import com.poiji.exception.PoijiException;
import org.apache.poi.util.LocaleUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiOptionsTest {

    @Mock
    private Casting casting;

    @Mock
    private Formatting formatting;

    @Mock
    private PoijiLogCellFormat poijiLogCellFormat;

    @Mock
    private PoijiNumberFormat numberFormat;

    @InjectMocks
    private PoijiOptions poijiOptions;

    @BeforeEach
    public void setup() {
        poijiOptions = new PoijiOptions();
    }

    @Test
    public void testGetPoijiNumberFormat() {
        // Arrange
        when(casting.getPoijiNumberFormat()).thenReturn(numberFormat);

        // Act
        poijiOptions.setCasting(casting);

        // Assert
        assertThat(poijiOptions.getPoijiNumberFormat()).isEqualTo(numberFormat);
    }

    @Test
    public void testSetPoijiNumberFormat() {
        // Arrange
        PoijiNumberFormat numberFormat = new PoijiNumberFormat();

        // Act
        poijiOptions.setCasting(casting);

        // Assert
        assertThat(poijiOptions.getPoijiNumberFormat()).isEqualTo(numberFormat);
    }

    @Test
    public void testGetPoijiLogCellFormat() {
        // Arrange
        when(poijiLogCellFormat.getPoijiLogCellFormat()).thenReturn(poijiLogCellFormat);

        // Act
        poijiOptions.setPoijiLogCellFormat(poijiLogCellFormat);

        // Assert
        assertThat(poijiOptions.getPoijiCellFormat()).isEqualTo(poijiLogCellFormat);
    }

    @Test
    public void testSetPoijiLogCellFormat() {
        // Arrange
        PoijiLogCellFormat poijiLogCellFormat = new PoijiLogCellFormat();

        // Act
        poijiOptions.setPoijiLogCellFormat(poijiLogCellFormat);

        // Assert
        assertThat(poijiOptions.getPoijiCellFormat()).isEqualTo(poijiLogCellFormat);
    }

    @Test
    public void testSetSkip() {
        // Arrange
        int skip = 10;

        // Act
        poijiOptions.setSkip(skip);

        // Assert
        assertThat(poijiOptions.skip()).isEqualTo(skip);
    }

    @Test
    public void testGetLimit() {
        // Arrange
        int limit = 10;

        // Act
        poijiOptions.setLimit(limit);

        // Assert
        assertThat(poijiOptions.getLimit()).isEqualTo(limit);
    }

    @Test
    public void testSetLimit() {
        // Arrange
        int limit = 10;

        // Act
        poijiOptions.setLimit(limit);

        // Assert
        assertThat(poijiOptions.getLimit()).isEqualTo(limit);
    }

    @Test
    public void testSetDatePattern() {
        // Arrange
        String datePattern = "yyyy-MM-dd";

        // Act
        poijiOptions.setDatePattern(datePattern);

        // Assert
        assertThat(poijiOptions.datePattern()).isEqualTo(datePattern);
    }

    @Test
    public void testSetDateFormatter() {
        // Arrange
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Act
        poijiOptions.setDateFormatter(dateFormatter);

        // Assert
        assertThat(poijiOptions.dateFormatter()).isEqualTo(dateFormatter);
    }

    @Test
    public void testSetTimeFormatter() {
        // Arrange
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Act
        poijiOptions.setTimeFormatter(timeFormatter);

        // Assert
        assertThat(poijiOptions.timeFormatter()).isEqualTo(timeFormatter);
    }

    @Test
    public void testSetDateTimeFormatter() {
        // Arrange
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Act
        poijiOptions.setDateTimeFormatter(dateTimeFormatter);

        // Assert
        assertThat(poijiOptions.dateTimeFormatter()).isEqualTo(dateTimeFormatter);
    }

    @Test
    public void testSetPreferNullOverDefault() {
        // Arrange
        boolean preferNullOverDefault = true;

        // Act
        poijiOptions.setPreferNullOverDefault(preferNullOverDefault);

        // Assert
        assertThat(poijiOptions.preferNullOverDefault()).isEqualTo(preferNullOverDefault);
    }

    @Test
    public void testGetPassword() {
        // Arrange
        String password = "password";

        // Act
        poijiOptions.setPassword(password);

        // Assert
        assertThat(poijiOptions.getPassword()).isEqualTo(password);
    }

    @Test
    public void testSetPassword() {
        // Arrange
        String password = "password";

        // Act
        poijiOptions.setPassword(password);

        // Assert
        assertThat(poijiOptions.getPassword()).isEqualTo(password);
    }

    @Test
    public void testDatePattern() {
        // Arrange
        String datePattern = "yyyy-MM-dd";

        // Act
        poijiOptions.setDatePattern(datePattern);

        // Assert
        assertThat(poijiOptions.datePattern()).isEqualTo(datePattern);
    }

    @Test
    public void testDateFormatter() {
        // Arrange
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Act
        poijiOptions.setDateFormatter(dateFormatter);

        // Assert
        assertThat(poijiOptions.dateFormatter()).isEqualTo(dateFormatter);
    }

    @Test
    public void testTimeFormatter() {
        // Arrange
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Act
        poijiOptions.setTimeFormatter(timeFormatter);

        // Assert
        assertThat(poijiOptions.timeFormatter()).isEqualTo(timeFormatter);
    }

    @Test
    public void testDateTimeFormatter() {
        // Arrange
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Act
        poijiOptions.setDateTimeFormatter(dateTimeFormatter);

        // Assert
        assertThat(poijiOptions.dateTimeFormatter()).isEqualTo(dateTimeFormatter);
    }

    @Test
    public void testPreferNullOverDefault() {
        // Arrange
        boolean preferNullOverDefault = true;

        // Act
        poijiOptions.setPreferNullOverDefault(preferNullOverDefault);

        // Assert
        assertThat(poijiOptions.preferNullOverDefault()).isEqualTo(preferNullOverDefault);
    }

    @Test
    public void testSkip() {
        // Arrange
        int skip = 10;

        // Act
        poijiOptions.setSkip(skip);