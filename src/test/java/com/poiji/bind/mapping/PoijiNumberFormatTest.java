```java
package com.poiji.bind.mapping;

import org.apache.poi.xssf.model.StylesTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.SortedMap;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiNumberFormatTest {

    @Mock
    private StylesTable stylesTable;

    @InjectMocks
    private PoijiNumberFormat poijiNumberFormat;

    @BeforeEach
    void setup() {
        poijiNumberFormat.putNumberFormat((short) 1, "fmt1");
        poijiNumberFormat.putNumberFormat((short) 2, "fmt2");
    }

    @Test
    void testPutNumberFormat() {
        poijiNumberFormat.putNumberFormat((short) 3, "fmt3");
        assertThat(poijiNumberFormat.numberFormats.size()).isEqualTo(3);
        assertThat(poijiNumberFormat.numberFormats.get((short) 3)).isEqualTo("fmt3");
    }

    @Test
    void testGetNumberFormatAt() {
        assertThat(poijiNumberFormat.getNumberFormatAt((short) 1)).isEqualTo("fmt1");
        assertThat(poijiNumberFormat.getNumberFormatAt((short) 2)).isEqualTo("fmt2");
        assertThat(poijiNumberFormat.getNumberFormatAt((short) 3)).isNull();
    }

    @Test
    void testOverrideExcelNumberFormats() {
        when(stylesTable.putNumberFormat(any(), any())).thenReturn(true);
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);
        verify(stylesTable, times(2)).putNumberFormat(any(), any());
    }

    @Test
    void testOverrideExcelNumberFormatsStylesTableNull() {
        poijiNumberFormat.overrideExcelNumberFormats(null);
        verify(stylesTable, never()).putNumberFormat(any(), any());
    }

    @Test
    void testOverrideExcelNumberFormatsStylesTableEmpty() {
        poijiNumberFormat.overrideExcelNumberFormats(new StylesTable());
        verify(stylesTable, never()).putNumberFormat(any(), any());
    }

    @Test
    void testOverrideExcelNumberFormatsStylesTablePutNumberFormatThrows() {
        when(stylesTable.putNumberFormat(any(), any())).thenThrow(new RuntimeException());
        assertThatThrownBy(() -> poijiNumberFormat.overrideExcelNumberFormats(stylesTable))
                .isInstanceOf(RuntimeException.class);
    }
}
```