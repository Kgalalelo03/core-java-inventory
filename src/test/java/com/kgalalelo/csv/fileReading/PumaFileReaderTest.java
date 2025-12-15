package com.kgalalelo.csv.fileReading;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class PumaFileReaderTest {
    PumaFileReader reader = new PumaFileReader();
    
    @Test
    void testReadData_parsesCorrectly() throws IOException {
        NikeFileReader reader = new NikeFileReader();
        reader.setFilePath("src/test/resources/puma/puma-1.csv");

        List<InventoryItem> items = reader.readData();

        assertEquals(6, items.size());  // adjust to your actual field names
    }


}
