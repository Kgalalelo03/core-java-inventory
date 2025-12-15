package com.kgalalelo.csv.inventoryItem;

import java.util.Objects;

public class InventoryItem {

    private final String id;
    private final String brand;
    private final String color;
    private final String type;
    private final String size;
    private String price;

    public InventoryItem(
        String id,
        String brand,
        String color,
        String size,
        String type,
        String price
    ) {
        this.id = id;
        this.brand = brand;
        this.color = color;
        this.size = size;
        this.type = type;
        this.price = price;
    }

    public InventoryItem(
        String id,
        String brand,
        String color,
        String size,
        String type) {
        this.id = id;
        this.brand = brand;
        this.color = color;
        this.size = size;
        this.type = type;
    }

    public String getId() {
        return this.id;
    }

    public String getColor() {
        return this.color;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getSize() {
        return this.size;
    }

    public String getType() {
        return this.type;
    }

    public String getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return getPrice() != null
                ? String.format(
                        "id = %s, brand = %s, color = %s, size = %s, type = %s, price = %s",
                        id, brand, color, size, type, price)
                : String.format(
                        "id = %s, brand = %s, color = %s, size = %s, type = %s",
                        id, brand, color, size, type);
    }

    @Override
    public boolean equals(Object comparedObject) {
        if (this == comparedObject) {
            return true;
        }

        if (!(comparedObject instanceof InventoryItem)) {
            return false;
        }

        InventoryItem comparedInventoryItem = (InventoryItem) comparedObject;

        return Objects.equals(id, comparedInventoryItem.id)
                && Objects.equals(brand, comparedInventoryItem.brand)
                && Objects.equals(color, comparedInventoryItem.color)
                && Objects.equals(type, comparedInventoryItem.type)
                && Objects.equals(size, comparedInventoryItem.size)
                && Objects.equals(price, comparedInventoryItem.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, brand, color, size, type, price);
    }
}
