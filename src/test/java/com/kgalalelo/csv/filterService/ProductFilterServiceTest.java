package com.kgalalelo.csv.filterService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.kgalalelo.csv.data.TestInventoryDataProvider;
import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class ProductFilterServiceTest {
    private List<InventoryItem> testData;
    private ProductFilterService filterService;

    @BeforeEach
    void setUp() {
        testData = new ArrayList<>();
        testData.add(new InventoryItem("1", "NIKE", "black", "10", "SHOE", "1000"));
        testData.add(new InventoryItem("2", "PUMA", "white", "6", "SHIRT"));
        testData.add(new InventoryItem("3", "NIKE", "red", "8", "SHOE", "1000"));
        testData.add(new InventoryItem("4", "PUMA", "blue", "10", "SHIRT"));
        testData.add(new InventoryItem("5", "NIKE", "orange", "7", "SHIRT", "5000"));
        
        filterService = new ProductFilterService(new TestInventoryDataProvider(testData));
    }

    @Test
    void filterByColorShouldReturnMatchingItems() {
        String color = "black";
        
        List<InventoryItem> result = filterService.filterByColor(color);
        
        assertEquals(1, result.size());
        assertEquals("1", result.get(0).getId());
        assertEquals("black", result.get(0).getColor().toLowerCase());
    }

    @Test
    void filterByColorShouldReturnNoItems() {
        String color = "pink";
        
        List<InventoryItem> result = filterService.filterByColor(color);
        
        assertEquals(0, result.size());
    }

     @Test
    void filterBySizeShouldReturnMatchingItems() {
        String size = "10";
        
        List<InventoryItem> result = filterService.filterBySize(size);
        
        assertEquals(2, result.size());
        // Verify both items with size 10 are returned
        boolean hasFirstItem = result.stream().anyMatch(item -> item.getId().equals("1"));
        boolean hasFourthItem = result.stream().anyMatch(item -> item.getId().equals("4"));
        assertEquals(true, hasFirstItem);
        assertEquals(true, hasFourthItem);
    }

    @Test
    void filterBySizeShouldReturnNoItems() {
        String size = "12";
        
        List<InventoryItem> result = filterService.filterBySize(size);
        
        assertEquals(0, result.size());
    }
    
    @Test
    void filterByColorAndSizeShouldReturnMatchingItems() {
        String color = "black";
        String size = "10";
        
        List<InventoryItem> result = filterService.filterByColorAndSize(color, size);
        
        assertEquals(1, result.size());
        assertEquals("1", result.get(0).getId());
        assertEquals("black", result.get(0).getColor().toLowerCase());
        assertEquals("10", result.get(0).getSize());
    }
    
    @Test
    void filterByColorAndSizeShouldReturnNoItems() {
        String color = "black";
        String size = "6";
        
        List<InventoryItem> result = filterService.filterByColorAndSize(color, size);
        
        assertEquals(0, result.size());
    }
    
    @Test
    void filterBrandAndColorShouldReturnMatchingItems() {
        String brand = "nike";
        String color = "red";
        
        List<InventoryItem> result = filterService.filterBrandAndColor(brand, color);
        
        assertEquals(1, result.size());
        assertEquals("3", result.get(0).getId());
        assertEquals("NIKE", result.get(0).getBrand());
        assertEquals("red", result.get(0).getColor().toLowerCase());
    }
    
    @Test
    void filterBrandAndColorShouldReturnNoItems() {
        String brand = "adidas";
        String color = "black";
        
        List<InventoryItem> result = filterService.filterBrandAndColor(brand, color);
        
        assertEquals(0, result.size());
    }
    
    @Test
    void filterBrandAndSizeShouldReturnMatchingItems() {
        String brand = "puma";
        String size = "10";
        
        List<InventoryItem> result = filterService.filterBrandAndSize(brand, size);
        
        assertEquals(1, result.size());
        assertEquals("4", result.get(0).getId());
        assertEquals("PUMA", result.get(0).getBrand());
        assertEquals("10", result.get(0).getSize());
    }
    
    @Test
    void filterBrandAndSizeShouldReturnNoItems() {
        String brand = "nike";
        String size = "9";
        
        List<InventoryItem> result = filterService.filterBrandAndSize(brand, size);
        
        assertEquals(0, result.size());
    }
    
    @Test
    void filterBrandAndColorShouldBeCaseInsensitiveForBrand() {
        String brand = "nike";  
        String color = "red";
        
        List<InventoryItem> result = filterService.filterBrandAndColor(brand, color);
        
        assertEquals(1, result.size());
        assertEquals("3", result.get(0).getId());
    }
    
    @Test
    void filterByShouldHandleEmptyResultsGracefully() {
        testData.clear(); 
        filterService = new ProductFilterService(new TestInventoryDataProvider(testData));
        
        List<InventoryItem> result = filterService.filterBySize("10");
        
        assertEquals(0, result.size());
    }
}