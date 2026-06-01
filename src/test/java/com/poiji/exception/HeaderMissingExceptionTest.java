```java
package com.poiji.exception;

import com.poiji.exception.HeaderMissingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HeaderMissingExceptionTest {

    @Mock
    private PoijiException poijiException;

    @InjectMocks
    private HeaderMissingException headerMissingException;

    @BeforeEach
    void setup() {
        when(poijiException.getMessage()).thenReturn("Mocked message");
    }

    @Test
    void testHeaderMissingExceptionWithMissingExcelCellHeaders() {
        // Arrange
        Set<Integer> missingExcelCellHeaders = Set.of(1, 2, 3);
        Set<String> missingExcelCellNameHeaders = Set.of("header1", "header2");

        // Act
        HeaderMissingException exception = new HeaderMissingException("Mocked message", missingExcelCellHeaders, missingExcelCellNameHeaders);

        // Assert
        assertThat(exception.getMissingExcelCellHeaders()).isEqualTo(missingExcelCellHeaders);
        assertThat(exception.getMissingExcelCellNameHeaders()).isEqualTo(missingExcelCellNameHeaders);
    }

    @Test
    void testHeaderMissingExceptionWithMissingExcelCellNameHeaders() {
        // Arrange
        Set<Integer> missingExcelCellHeaders = Set.of(1, 2, 3);
        Set<String> missingExcelCellNameHeaders = Set.of("header1", "header2");

        // Act
        HeaderMissingException exception = new HeaderMissingException("Mocked message", missingExcelCellHeaders, missingExcelCellNameHeaders);

        // Assert
        assertThat(exception.getMissingExcelCellHeaders()).isEqualTo(missingExcelCellHeaders);
        assertThat(exception.getMissingExcelCellNameHeaders()).isEqualTo(missingExcelCellNameHeaders);
    }

    @Test
    void testHeaderMissingExceptionWithNullMissingExcelCellHeaders() {
        // Arrange
        Set<Integer> missingExcelCellHeaders = null;
        Set<String> missingExcelCellNameHeaders = Set.of("header1", "header2");

        // Act and Assert
        assertThatThrownBy(() -> new HeaderMissingException("Mocked message", missingExcelCellHeaders, missingExcelCellNameHeaders))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void testHeaderMissingExceptionWithNullMissingExcelCellNameHeaders() {
        // Arrange
        Set<Integer> missingExcelCellHeaders = Set.of(1, 2, 3);
        Set<String> missingExcelCellNameHeaders = null;

        // Act and Assert
        assertThatThrownBy(() -> new HeaderMissingException("Mocked message", missingExcelCellHeaders, missingExcelCellNameHeaders))
                .isInstanceOf(NullPointerException.class);
    }
}
```