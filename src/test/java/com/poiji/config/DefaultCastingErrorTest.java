```java
package com.poiji.config;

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
public class DefaultCastingErrorTest {

    @Mock
    private Exception exceptionMock;

    @InjectMocks
    private DefaultCastingError defaultCastingError;

    @BeforeEach
    void setup() {
        when(exceptionMock.getMessage()).thenReturn("Test exception message");
    }

    @Test
    void testDefaultCastingErrorConstructor() {
        String value = "Test value";
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, exceptionMock);
        assertThat(defaultCastingError.getValue()).isEqualTo(value);
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isEqualTo(exceptionMock);
    }

    @Test
    void testDefaultCastingErrorConstructorNullValue() {
        String value = null;
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, exceptionMock);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isEqualTo(exceptionMock);
    }

    @Test
    void testGetters() {
        String value = "Test value";
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, exceptionMock);
        assertThat(defaultCastingError.getValue()).isEqualTo(value);
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isEqualTo(exceptionMock);
    }

    @Test
    void testGettersNullValue() {
        String value = null;
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, exceptionMock);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isEqualTo(exceptionMock);
    }

    @Test
    void testGettersException() {
        String value = "Test value";
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, exceptionMock);
        assertThat(defaultCastingError.getValue()).isEqualTo(value);
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isEqualTo(exceptionMock);
    }

    @Test
    void testGettersExceptionNull() {
        String value = null;
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, null);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isNull();
    }

    @Test
    void testGettersExceptionNullValue() {
        String value = null;
        Object defaultValue = "Test default value";
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, null);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo(defaultValue);
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isNull();
    }

    @Test
    void testGettersExceptionNullValueNull() {
        String value = null;
        Object defaultValue = null;
        String sheetName = "Test sheet name";
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, null);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isEqualTo(sheetName);
        assertThat(defaultCastingError.getRow()).isEqualTo(row);
        assertThat(defaultCastingError.getColumn()).isEqualTo(column);
        assertThat(defaultCastingError.getException()).isNull();
    }

    @Test
    void testGettersExceptionNullValueNullValue() {
        String value = null;
        Object defaultValue = null;
        String sheetName = null;
        int row = 1;
        int column = 1;
        DefaultCastingError defaultCastingError = new DefaultCastingError(value, defaultValue, sheetName, row, column, null);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isNull