package com.kgalalelo.csv.fileReading;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class NikeFileReaderTest {

    NikeFileReader reader = new NikeFileReader();
    
    @Test
    void testReadData_parsesCorrectly() throws IOException {
        NikeFileReader reader = new NikeFileReader();
        reader.setFilePath("src/test/resources/nike/nike-1.csv");

        List<InventoryItem> items = reader.readData();

        assertEquals(7, items.size());  
    }

}
