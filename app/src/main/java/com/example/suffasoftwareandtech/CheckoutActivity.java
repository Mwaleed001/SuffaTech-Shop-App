package com.example.suffasoftwareandtech;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class CheckoutActivity extends AppCompatActivity {

    TextView tvOrderItems;
    EditText etAddress;
    Button btnFindMap, btnPlaceOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.checkout_title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvOrderItems = findViewById(R.id.tvOrderItems);
        etAddress = findViewById(R.id.etAddress);
        btnFindMap = findViewById(R.id.btnFindMap);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        showOrderItems();

        btnFindMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMap();
            }
        });

        btnPlaceOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                placeOrder();
            }
        });
    }

    // Cart ke products aur total dikhana
    private void showOrderItems() {
        ArrayList<Product> items = CartData.getCartItems();

        if (items.isEmpty()) {
            tvOrderItems.setText("No items in cart");
            return;
        }

        StringBuilder text = new StringBuilder();
        long total = 0;

        for (int i = 0; i < items.size(); i++) {
            Product p = items.get(i);
            text.append(i + 1).append(". ")
                    .append(p.getName()).append("  -  ")
                    .append(p.getPrice()).append("\n");
            total += getPriceNumber(p.getPrice());
        }

        text.append("\nTotal: Rs ").append(String.format("%,d", total));
        tvOrderItems.setText(text.toString());
    }

    // "Rs 145,000" se sirf number (145000) nikalna
    private long getPriceNumber(String price) {
        String digits = price.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) {
            return 0;
        }
        return Long.parseLong(digits);
    }

    // Google Maps kholna
    private void openMap() {
        String address = etAddress.getText().toString().trim();

        if (address.isEmpty()) {
            etAddress.setError("Enter your address first");
            etAddress.requestFocus();
            return;
        }

        // Pehle Maps app try karo
        Uri mapUri = Uri.parse("geo:0,0?q=" + Uri.encode(address));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);

        try {
            startActivity(mapIntent);
        } catch (ActivityNotFoundException e) {
            // Maps app na ho to browser mein Google Maps kholo
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(address));
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, webUri));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "No map or browser app found", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Order place karna
    private void placeOrder() {
        if (CartData.getCartItems().isEmpty()) {
            Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show();
            return;
        }

        String address = etAddress.getText().toString().trim();

        if (address.isEmpty()) {
            etAddress.setError("Address is required");
            etAddress.requestFocus();
            return;
        }

        if (address.length() < 10) {
            etAddress.setError("Enter a complete address");
            etAddress.requestFocus();
            return;
        }

        Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show();

        CartData.clearCart();

        Intent intent = new Intent(CheckoutActivity.this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}