package com.example.suffasoftwareandtech;

public class Product {

    private String name;
    private String category;   // "Laptop" ya "Mobile"
    private String price;
    private String details;

    public Product(String name, String category, String price, String details) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getPrice() {
        return price;
    }

    public String getDetails() {
        return details;
    }


}
