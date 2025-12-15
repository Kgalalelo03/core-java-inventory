package com.kgalalelo.csv.fileReading;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class CsvFileProcessor implements Runnable {
    private final CsvFileReader fileReader;
    private final String directoryPath;
    private final Set<String> processedFiles = new HashSet<>();
    private final ConcurrentHashMap<String, InventoryItem> dataStore;
    private final String uniqueKeyField; 

    public CsvFileProcessor(
        CsvFileReader fileReader, 
        String directoryPath, 
        String uniqueKeyField,
        ConcurrentHashMap<String, InventoryItem> dataStore
    ) {
        this.fileReader = fileReader;
        this.directoryPath = directoryPath;
        this.uniqueKeyField = uniqueKeyField;
        this.dataStore = dataStore;
    }

    public void startProcessing() {
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(this, 0, 30, TimeUnit.SECONDS);
    }

    @Override
    public void run() {
        try {
            checkForNewFiles();
        } catch (IOException e) {
            System.err.println("Error checking for new files: " + e.getMessage());
        }
    }

    private void checkForNewFiles() throws IOException {
        Path dir = Paths.get(directoryPath);
        
        if (!Files.exists(dir)) {
            Files.createDirectories(dir);
            System.out.println("Created directory: " + directoryPath);
            return;
        }
        
        List<Path> files = Files.list(dir)
                .filter(path -> path.toString().endsWith(".csv"))
                .collect(Collectors.toList());

        for (Path file : files) {
            String fileName = file.getFileName().toString();
            if (!processedFiles.contains(fileName)) {
                processFile(file);
                processedFiles.add(fileName);
            }
        }
    }

    private void processFile(Path file) {
        try {
            if (fileReader instanceof NikeFileReader) {
                ((NikeFileReader) fileReader).setFilePath(file.toString());
            } else if (fileReader instanceof PumaFileReader) {
                ((PumaFileReader) fileReader).setFilePath(file.toString());
            }

            List<InventoryItem> newData = fileReader.readData();
            
            for (InventoryItem record : newData) {
                String key = record.getId();
                if (key != null) {
                    dataStore.put(key, record);
                }
            }
            
            System.out.println("Processed file: " + file.getFileName() + 
                              " - Records in this file: " + newData.size() +
                              " - Total unique records: " + dataStore.size());
        } catch (IOException e) {
            System.err.println("Error processing file " + file.getFileName() + ": " + e.getMessage());
        }
    }
}