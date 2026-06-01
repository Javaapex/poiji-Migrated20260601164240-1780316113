package com.poiji.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PoijiMultiRowExceptionTest {

    private List<PoijiRowSpecificException> mockErrors;

    @BeforeEach
    void setUp() {
        mockErrors = new ArrayList<>();
        mockErrors.add(new PoijiMultiRowException.PoijiRowSpecificException("col1", "field1", 1));
        mockErrors.add(new PoijiMultiRowException.PoijiRowSpecificException("col2", "field2", 2));
    }

    @Test
    void testConstructorWithMessageAndErrors() {
        String message = "Multiple row errors occurred";
        PoijiMultiRowException exception = new PoijiMultiRowException(message, mockErrors);

        assertEquals(message, exception.getMessage());
        assertEquals(mockErrors, exception.getErrors());
    }

    @Test
    void testConstructorWithNullErrors() {
        String message = "Test message";
        PoijiMultiRowException exception = new PoijiMultiRowException(message, null);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getErrors());
    }

    @Test
    void testGetErrorsReturnsImmutableList() {
        PoijiMultiRowException exception = new PoijiMultiRowException("test", mockErrors);
        List<PoijiRowSpecificException> retrievedErrors = exception.getErrors();

        assertNotNull(retrievedErrors);
        assertEquals(2, retrievedErrors.size());
        assertSame(mockErrors, retrievedErrors);
    }

    @Test
    void testPoijiRowSpecificExceptionConstructorSetsCorrectMessage() {
        PoijiRowSpecificException rowException = new PoijiRowSpecificException("columnA", "fieldB", 5);

        String expectedMessage = "Cell value of column 'columnA' is null, so cannot be applied to mandatory field 'fieldB'. ;Row 5";
        assertEquals(expectedMessage, rowException.getMessage());
    }

    @Test
    void testPoijiRowSpecificExceptionGetterMethods() {
        PoijiRowSpecificException rowException = new PoijiRowSpecificException("colName", "fieldName", 10);

        assertEquals("colName", rowException.getColumnName());
        assertEquals("fieldName", rowException.getFieldName());
        assertEquals(Integer.valueOf(10), rowException.getRowNum());
    }

    @Test
    void testPoijiRowSpecificExceptionWithNullValues() {
        PoijiRowSpecificException rowException = new PoijiRowSpecificException(null, null, null);

        assertNull(rowException.getColumnName());
        assertNull(rowException.getFieldName());
        assertNull(rowException.getRowNum());
    }

    @Test
    void testPoijiRowSpecificExceptionMessageFormatting() {
        PoijiRowSpecificException rowException = new PoijiRowSpecificException("Email", "emailAddress", 42);

        String expectedMessage = "Cell value of column 'Email' is null, so cannot be applied to mandatory field 'emailAddress'. ;Row 42";
        assertEquals(expectedMessage, rowException.getMessage());
    }
}