package com.kgalalelo.csv.data;

import java.io.IOException;
import java.util.List;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public interface InventoryDataProvider {
    List<InventoryItem> getInventoryData() throws IOException;
}
