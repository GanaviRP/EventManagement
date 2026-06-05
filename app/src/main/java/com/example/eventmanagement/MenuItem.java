package com.example.eventmanagement;

public class MenuItem {
    private final String name;
    private final String description;
    private final double price;  // Price of the food item

    public MenuItem(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }
}
