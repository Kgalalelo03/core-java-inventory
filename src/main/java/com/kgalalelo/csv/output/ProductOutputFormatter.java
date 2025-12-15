package com.kgalalelo.csv.output;

import java.util.List;

import com.kgalalelo.csv.inventoryItem.InventoryItem;

public class ProductOutputFormatter {
    public void formatOutput(List<InventoryItem> products) {
        for (int i = 0; i < products.size(); i++) {
            InventoryItem product = products.get(i);
            String id = products.get(i).getId();
            String brand = products.get(i).getBrand();
            String color = products.get(i).getColor();
            String size = products.get(i).getSize();
            String type = products.get(i).getType();

            StringBuilder formattedString = new StringBuilder();
            formattedString.append( String.format(
                "item%d -> id = %s, brand = %s, color = %s, size = %s, type = %s", 
                i + 1, 
                id, 
                brand, 
                color, size, type));

            if (product.getPrice() != null) {
                String price = product.getPrice();
                formattedString.append(String.format(", price = %s", price));
            }
            
            System.out.println(formattedString.toString());
        }
    }
}
