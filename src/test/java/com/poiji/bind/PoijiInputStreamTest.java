```java
package com.poiji.bind;

import com.poiji.bind.PoijiInputStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.InputStream;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiInputStreamTest {

    @Mock
    private InputStream inputStream;

    @InjectMocks
    private PoijiInputStream<PoijiInputStream> poijiInputStream;

    @BeforeEach
    public void setup() {
        poijiInputStream = new PoijiInputStream<>(inputStream);
    }

    @Test
    public void testStream_ReturnsInputStream() {
        // Given
        when(inputStream instanceof InputStream).thenReturn(true);

        // When
        InputStream result = poijiInputStream.stream();

        // Then
        assertThat(result).isSameAs(inputStream);
    }

    @Test
    public void testStream_NullInputStream_ThrowsNullPointerException() {
        // Given
        when(inputStream).thenReturn(null);

        // When
        // Then
        assertThatThrownBy(poijiInputStream::stream).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testStream_EmptyInputStream_ReturnsEmptyInputStream() {
        // Given
        when(inputStream.available()).thenReturn(0);

        // When
        InputStream result = poijiInputStream.stream();

        // Then
        assertThat(result.available()).isEqualTo(0);
    }

    @Test
    public void testStream_NonInputStream_ThrowsClassCastException() {
        // Given
        when(inputStream instanceof Object).thenReturn(true);

        // When
        // Then
        assertThatThrownBy(poijiInputStream::stream).isInstanceOf(ClassCastException.class);
    }
}
```