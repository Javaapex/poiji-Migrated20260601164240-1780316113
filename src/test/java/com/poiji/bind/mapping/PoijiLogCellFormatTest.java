package com.poiji.bind.mapping;

import org.apache.poi.ss.util.CellAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PoijiLogCellFormatTest {

    private PoijiLogCellFormat poijiLogCellFormat;

    @BeforeEach
    void setUp() {
        poijiLogCellFormat = new PoijiLogCellFormat();
    }

    @Test
    void testFormatsReturnsEmptyListInitially() {
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertNotNull(formats);
        assertTrue(formats.isEmpty());
    }

    @Test
    void testAddFormatAddsCorrectlyToFormatsList() {
        CellAddress cellAddress = new CellAddress("A1");
        short formatIndex = 1;
        String formatString = "format";
        String cellType = "string";
        String cellStyleStr = "style";

        poijiLogCellFormat.addFormat(cellAddress, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals(formatString, internalCellFormat.getFormatString());
        assertEquals(cellType, internalCellFormat.getCellType());
        assertEquals(cellStyleStr, internalCellFormat.getCellStypeStr());
    }

    @Test
    void testAddFormatWithNullCellAddress() {
        short formatIndex = 1;
        String formatString = "format";
        String cellType = "string";
        String cellStyleStr = "style";

        poijiLogCellFormat.addFormat(null, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertNull(internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals(formatString, internalCellFormat.getFormatString());
        assertEquals(cellType, internalCellFormat.getCellType());
        assertEquals(cellStyleStr, internalCellFormat.getCellStypeStr());
    }

    @Test
    void testMultipleAddFormatCalls() {
        CellAddress cellAddress1 = new CellAddress("A1");
        CellAddress cellAddress2 = new CellAddress("B2");

        poijiLogCellFormat.addFormat(cellAddress1, (short) 1, "format1", "type1", "style1");
        poijiLogCellFormat.addFormat(cellAddress2, (short) 2, "format2", "type2", "style2");

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(2, formats.size());

        PoijiLogCellFormat.InternalCellFormat first = formats.get(0);
        assertEquals(cellAddress1, first.getCellAddress());
        assertEquals((short) 1, first.getFormatIndex());
        assertEquals("format1", first.getFormatString());
        assertEquals("type1", first.getCellType());
        assertEquals("style1", first.getCellStypeStr());

        PoijiLogCellFormat.InternalCellFormat second = formats.get(1);
        assertEquals(cellAddress2, second.getCellAddress());
        assertEquals((short) 2, second.getFormatIndex());
        assertEquals("format2", second.getFormatString());
        assertEquals("type2", second.getCellType());
        assertEquals("style2", second.getCellStypeStr());
    }

    @Test
    void testAddFormatWithEmptyStrings() {
        CellAddress cellAddress = new CellAddress("C3");
        short formatIndex = 0;
        String formatString = "";
        String cellType = "";
        String cellStyleStr = "";

        poijiLogCellFormat.addFormat(cellAddress, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals("", internalCellFormat.getFormatString());
        assertEquals("", internalCellFormat.getCellType());
        assertEquals("", internalCellFormat.getCellStypeStr());
    }
}