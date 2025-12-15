package com.kgalalelo.csv.fileReading;

import java.io.IOException;
import java.util.List;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public interface CsvFileReader {
    List<InventoryItem> readData() throws IOException;

}
