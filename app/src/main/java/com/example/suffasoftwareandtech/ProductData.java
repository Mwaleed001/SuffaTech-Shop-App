package com.example.suffasoftwareandtech;

import java.util.ArrayList;

public class ProductData {

    private static ArrayList<Product> laptops;
    private static ArrayList<Product> mobiles;

    // Sirf Laptops ki list (ek hi baar banti hai)
    public static ArrayList<Product> getLaptops() {
        if (laptops == null) {
            laptops = new ArrayList<>();
            laptops.add(new Product("HP Pavilion 15", "Laptop", "Rs 145,000", "Core i5, 8GB RAM, 512GB SSD"));
            laptops.add(new Product("Dell Inspiron 14", "Laptop", "Rs 130,000", "Core i3, 8GB RAM, 256GB SSD"));
            laptops.add(new Product("Lenovo IdeaPad 3", "Laptop", "Rs 120,000", "Ryzen 5, 8GB RAM, 512GB SSD"));
            laptops.add(new Product("Asus VivoBook 15", "Laptop", "Rs 135,000", "Core i5, 16GB RAM, 512GB SSD"));
            laptops.add(new Product("Acer Aspire 5", "Laptop", "Rs 125,000", "Core i5, 8GB RAM, 256GB SSD"));
            laptops.add(new Product("MacBook Air M1", "Laptop", "Rs 260,000", "Apple M1, 8GB RAM, 256GB SSD"));
        }
        return laptops;
    }

    // Sirf Mobiles ki list (ek hi baar banti hai)
    public static ArrayList<Product> getMobiles() {
        if (mobiles == null) {
            mobiles = new ArrayList<>();
            mobiles.add(new Product("Samsung Galaxy A54", "Mobile", "Rs 110,000", "8GB RAM, 128GB, 50MP camera"));
            mobiles.add(new Product("iPhone 13", "Mobile", "Rs 190,000", "4GB RAM, 128GB, A15 chip"));
            mobiles.add(new Product("Xiaomi Redmi Note 12", "Mobile", "Rs 60,000", "6GB RAM, 128GB, 50MP camera"));
            mobiles.add(new Product("Infinix Note 30", "Mobile", "Rs 45,000", "8GB RAM, 256GB, 5000mAh battery"));
            mobiles.add(new Product("Oppo Reno 8", "Mobile", "Rs 95,000", "8GB RAM, 256GB, 64MP camera"));
            mobiles.add(new Product("Vivo V27", "Mobile", "Rs 100,000", "8GB RAM, 256GB, 50MP camera"));
        }
        return mobiles;
    }
}
