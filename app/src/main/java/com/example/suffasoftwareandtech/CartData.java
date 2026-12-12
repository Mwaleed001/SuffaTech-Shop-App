package com.example.suffasoftwareandtech;

import java.util.ArrayList;

public class CartData {

    private static ArrayList<Product> cartItems = new ArrayList<>();

    public static ArrayList<Product> getCartItems() {
        return cartItems;
    }

    public static void addToCart(Product product) {
        cartItems.add(product);
    }

    public static void clearCart() {
        cartItems.clear();
    }
}