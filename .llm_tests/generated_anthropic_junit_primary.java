```java
package com.poiji.bind.mapping;

import com.poiji.option.PoijiOptions;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiDataFormatterTest {

    @Mock
    private PoijiOptions poijiOptions;

    @InjectMocks
    private PoijiDataFormatter poijiDataFormatter;

    @BeforeEach
    void setup() {
        poijiDataFormatter = new PoijiDataFormatter(poijiOptions);
    }

    @Test
    void testFormatRawCellContents_RawDataEnabled_ReturnsTextRepresentation() {
        // Arrange
        when(poijiOptions.isRawData()).thenReturn(true);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;

        // Act
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);

        // Assert
        assertThat(result).isEqualTo(NumberToTextConverter.toText(value));
    }

    @Test
    void testFormatRawCellContents_RawDataDisabled_ReturnsDefaultRepresentation() {
        // Arrange
        when(poijiOptions.isRawData()).thenReturn(false);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;

        // Act
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);

        // Assert
        assertThat(result).isEqualTo(super.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));
    }

    @Test
    void testFormatRawCellContents_NullValue_ThrowsNullPointerException() {
        // Arrange
        double value = null;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));
    }

    @Test
    void testFormatRawCellContents_EmptyFormatString_ReturnsDefaultRepresentation() {
        // Arrange
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;

        // Act
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);

        // Assert
        assertThat(result).isEqualTo(super.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));
    }
}
```