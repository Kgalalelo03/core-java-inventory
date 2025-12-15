package com.kgalalelo.csv.combineData;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.kgalalelo.csv.data.InventoryDataProvider;
import com.kgalalelo.csv.fileReading.NikeFileReader;
import com.kgalalelo.csv.fileReading.PumaFileReader;
import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class CsvDataCombiner implements InventoryDataProvider {
    private final List<InventoryItem> combinedData;
    private final PumaFileReader pumaFileReader;
    private final NikeFileReader nikeFileReader;

    public CsvDataCombiner(PumaFileReader pumaFileReader, NikeFileReader nikeFileReader) {
        this.combinedData = new ArrayList<>();
        this.pumaFileReader = pumaFileReader;
        this.nikeFileReader = nikeFileReader;
        
    }

    @Override
    public List<InventoryItem> getInventoryData() throws IOException {
        return combineData();
    }


    public List<InventoryItem> combineData() throws IOException {
            List<InventoryItem> nike = nikeFileReader.readData();
            List<InventoryItem> puma = pumaFileReader.readData();
    
            combinedData.addAll(nike);
            combinedData.addAll(puma);

            return combinedData;
    }
}
