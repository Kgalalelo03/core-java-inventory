package com.kgalalelo.csv.data;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class DynamicDataProvider implements InventoryDataProvider {
    private final ConcurrentHashMap<String, InventoryItem> nikeData;
    private final ConcurrentHashMap<String, InventoryItem> pumaData;
    
    public DynamicDataProvider(
        ConcurrentHashMap<String, InventoryItem> nikeData,
        ConcurrentHashMap<String, InventoryItem> pumaData
    ) {
        this.nikeData = nikeData;
        this.pumaData = pumaData;
    }
    
    @Override
    public List<InventoryItem> getInventoryData() throws IOException {
        List<InventoryItem> combinedData = new ArrayList<>();
        combinedData.addAll(nikeData.values());
        combinedData.addAll(pumaData.values());
        return combinedData;
    }

}
