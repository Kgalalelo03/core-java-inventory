package com.kgalalelo.csv;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.kgalalelo.csv.fileReading.CsvFileProcessor;
import com.kgalalelo.csv.fileReading.NikeFileReader;
import com.kgalalelo.csv.fileReading.PumaFileReader;
import com.kgalalelo.csv.filterService.ProductFilterService;
import com.kgalalelo.csv.input.InputHandler;
import com.kgalalelo.csv.inventoryItem.InventoryItem;
import com.kgalalelo.csv.output.ProductOutputFormatter;
import com.kgalalelo.csv.data.DynamicDataProvider;


public class Main {
    private static final ConcurrentHashMap<String, InventoryItem> nikeData = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, InventoryItem> pumaData = new ConcurrentHashMap<>();
    
    public static void main(String[] args) throws FileNotFoundException, IOException {
        startBackgroundProcessors();
        
        try {
            System.out.println("Application Starting...");
            System.out.println("Loading...");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        InputHandler handler = new InputHandler();
        DynamicDataProvider dataProvider = new DynamicDataProvider(nikeData, pumaData);
        ProductFilterService filterService = new ProductFilterService(dataProvider);
        ProductOutputFormatter formatter = new ProductOutputFormatter();
        List<InventoryItem> result;

        Map<String, List<String>> menuMap = Map.of(
            "1", List.of("color"),
            "2", List.of("size"),
            "3", List.of("color", "size"),
            "4", List.of("brand", "color"),
            "5", List.of("brand", "size")
        );

        String menuText = """
                Choose search option:
                1. Color
                2. Size 
                3. Color and Size 
                4. Brand and Color
                5. Brand and Size
                Type 'exit' to quit: 
                """;
        
        while (true) { 
            System.out.println("\nCurrent product count - Nike: " + nikeData.size() + ", Puma: " + pumaData.size());
            String userChoice = handler.getOption(menuText + "Enter choice");
            
            if (userChoice == null) {
                System.out.println("Thank you, exiting program.");
                return;
            }

            List<String> filterCriteria = menuMap.get(userChoice);

            if (filterCriteria == null) {
                System.out.println("Invalid option, please try again.\n");
                continue;
            }

            Map<String, String> argsMap = new HashMap<>();
            boolean backToMenu = false;
            for (String criteria : filterCriteria) {
                String val = handler.getOption("Enter " + criteria + " (or 'exit' to return)");
                if (val == null) {
                    backToMenu = true;
                    break;
                }
                argsMap.put(criteria, val.toLowerCase());
            }
            if (backToMenu) {
                continue;
            }

            switch (userChoice) {
                case "1" -> result = filterService.filterByColor(
                    argsMap.get("color"));
                case "2" -> result = filterService.filterBySize(
                    argsMap.get("size"));
                case "3" -> result = filterService.filterByColorAndSize(
                                 argsMap.get("color"), argsMap.get("size"));
                case "4" -> result = filterService.filterBrandAndColor(
                                 argsMap.get("brand"), argsMap.get("color"));
                case "5" -> result = filterService.filterBrandAndSize(
                                 argsMap.get("brand"), argsMap.get("size"));
                default  -> throw new IllegalStateException("Unexpected choice: " + userChoice);
            }

            if (result.isEmpty()) {
                System.out.println("No results matching your search criteria.");
            } else {
                formatter.formatOutput(result);
            }
        }
    }
    
    private static void startBackgroundProcessors() {
        try {
            CsvFileProcessor nikeProcessor = new CsvFileProcessor(
                new NikeFileReader(),
                "src/main/resources/csv-files/nike/",
                "ID", 
                nikeData
            );
            
            CsvFileProcessor pumaProcessor = new CsvFileProcessor(
                new PumaFileReader(),
                "src/main/resources/csv-files/puma/",
                "ID", 
                pumaData
            );
            
            nikeProcessor.startProcessing();
            pumaProcessor.startProcessing();
            
            System.out.println("Background file processors started. Checking for new files every 30 seconds.");
        } catch (Exception e) {
            System.err.println("Error starting file processors: " + e.getMessage());
        }
    }
    
}
