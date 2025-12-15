package com.kgalalelo.csv.data;

import java.util.List;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class TestInventoryDataProvider implements InventoryDataProvider {
    private final List<InventoryItem> testData;

    public TestInventoryDataProvider(List<InventoryItem> testData) {
        this.testData = testData;
    }

    @Override
    public List<InventoryItem> getInventoryData() {
        return testData;
    }
}
