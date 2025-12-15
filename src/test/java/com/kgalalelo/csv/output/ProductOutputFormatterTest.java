package com.kgalalelo.csv.output;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class ProductOutputFormatterTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private List<InventoryItem> arrayList;
    ProductOutputFormatter formatter;
    String expectedOutput;
    String actualOutput;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreSystemOut() {
        System.setOut(originalOut);
    }
    
    @Test
    void testArrayListWithFiveItemsCorrectOutput() {
        InventoryItem item1 = new InventoryItem("1", "NIKE", "black", "10", "SHOE", "1000");
        InventoryItem item2 = new InventoryItem("2", "PUMA", "white", "6", "SHIRT");
        InventoryItem item3 = new InventoryItem("3", "NIKE", "red", "8", "SHOE", "1000");
        InventoryItem item4 = new InventoryItem("4", "PUMA", "blue", "10", "SHIRT");
        InventoryItem item5 = new InventoryItem("5", "NIKE", "orange", "7", "SHIRT", "5000");
        
        arrayList = List.of(item1, item2, item3, item4, item5);
        formatter = new ProductOutputFormatter();

        expectedOutput = """
            item1 -> id = 1, brand = NIKE, color = black, size = 10, type = SHOE, price = 1000
            item2 -> id = 2, brand = PUMA, color = white, size = 6, type = SHIRT
            item3 -> id = 3, brand = NIKE, color = red, size = 8, type = SHOE, price = 1000
            item4 -> id = 4, brand = PUMA, color = blue, size = 10, type = SHIRT
            item5 -> id = 5, brand = NIKE, color = orange, size = 7, type = SHIRT, price = 5000
            """;

        formatter.formatOutput(arrayList);
        actualOutput = outputStream.toString().trim().replace("\r\n", "\n");
        assertEquals(expectedOutput.trim(), actualOutput);
    } 

    @Test
    void testArrayListIsEmpty() {
        arrayList = new ArrayList<>();
        formatter = new ProductOutputFormatter();

        formatter.formatOutput(arrayList);

        expectedOutput = "";
        actualOutput = outputStream.toString().trim().replace("\r\n", "\n");

        assertEquals(expectedOutput.trim(), actualOutput);
    }
}
