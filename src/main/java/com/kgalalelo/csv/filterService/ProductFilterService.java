package com.kgalalelo.csv.filterService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.kgalalelo.csv.data.InventoryDataProvider;
import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class ProductFilterService {
    private final InventoryDataProvider dataProvider;

    public ProductFilterService(InventoryDataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    private List<InventoryItem> getCurrentData() {
        try {
            return dataProvider.getInventoryData();
        } catch (IOException e) {
            System.err.println("Error getting current data: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<InventoryItem> filterByColor(String color) {
        String colorLower = color.toLowerCase();
        return getCurrentData().stream()
            .filter(product -> product.getColor().toLowerCase().equals(colorLower))
            .toList();
    }

    public List<InventoryItem> filterBySize(String size) {
        return getCurrentData().stream()
            .filter(product -> product.getSize().equals(size))
            .toList();
    }
    
    public List<InventoryItem> filterByColorAndSize(String color, String size) {
        String colorLower = color.toLowerCase();
        return getCurrentData().stream()
            .filter(product -> 
                product.getColor().toLowerCase().equals(colorLower) && 
                product.getSize().equals(size))
            .toList();
    }

    public List<InventoryItem> filterBrandAndColor(String brand, String color) {
        String brandLower = brand.toLowerCase();
        String colorLower = color.toLowerCase();
        return getCurrentData().stream()
            .filter(product -> 
                product.getBrand().toLowerCase().equals(brandLower) && 
                product.getColor().toLowerCase().equals(colorLower))
            .toList();
    }

    public List<InventoryItem> filterBrandAndSize(String brand, String size) {
        String brandLower = brand.toLowerCase();
        return getCurrentData().stream()
            .filter(product ->  
                product.getBrand().toLowerCase().equals(brandLower) && 
                product.getSize().equals(size))
            .toList();
    }
}