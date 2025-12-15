package com.kgalalelo.csv.fileReading;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class NikeFileReader implements CsvFileReader {
    private String filePath;
    private BufferedReader reader;
    private List<InventoryItem> data;

    public NikeFileReader() {
        this.filePath = "src/main/resources/csv-files/nike"; 
        this.data = new ArrayList<>();
    }
    
    public void setFilePath(String filePath) throws FileNotFoundException {
        this.filePath = filePath;
        resetReader();
    }
    
    private void resetReader() throws FileNotFoundException {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                System.err.println("Error closing reader: " + e.getMessage());
            }
        }
        this.reader = new BufferedReader(new FileReader(filePath));
        this.data = new ArrayList<>(); 
    }

    @Override
    public List<InventoryItem> readData() throws IOException {
        if (reader == null) {
            resetReader();
        }
        
        String headerLine = reader.readLine();
        if (headerLine == null) {
            return data;
        }
        
        String[] headers = headerLine.split(",");
        String line = "";
        
        try {
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length != headers.length) {
                    continue;
                }
                
                InventoryItem item = headerLine.contains("PRICE") ? new InventoryItem(
                    values[0].trim(), 
                    values[1].trim(), 
                    values[2].trim(), 
                    values[3].trim(), 
                    values[4].trim(),
                    values[5].trim()
                ) : new InventoryItem(
                    values[0].trim(), 
                    values[1].trim(), 
                    values[2].trim(), 
                    values[3].trim(), 
                    values[4].trim()
                );

                
                data.add(item);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
            throw e;
        } catch (IOException e) {
            System.out.println("IOException error occurred: " + e.getMessage());
            throw e;
        } finally {
            reader.close();
        }
        
        return data;
    }
}