package com.example.suffasoftwareandtech;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    ListView listCart;
    TextView tvEmpty;
    Button btnClearCart, btnPurchase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.cart_title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        listCart = findViewById(R.id.listCart);
        tvEmpty = findViewById(R.id.tvEmpty);
        btnClearCart = findViewById(R.id.btnClearCart);
        btnPurchase = findViewById(R.id.btnPurchase);

        btnClearCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CartData.clearCart();
                showCart();
            }
        });

        btnPurchase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(CartActivity.this, CheckoutActivity.class));
            }
        });
    }

    // Checkout se wapas aane par cart dobara dikhao
    @Override
    protected void onResume() {
        super.onResume();
        showCart();
    }

    private void showCart() {
        ArrayList<Product> items = CartData.getCartItems();

        // Data source: cart ke products ko text mein badalna
        ArrayList<String> lines = new ArrayList<>();
        for (Product p : items) {
            lines.add(p.getName() + "  -  " + p.getPrice());
        }

        // ArrayAdapter banao aur ListView par lagao
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_1, lines);
        listCart.setAdapter(adapter);

        // Cart khali ho to message dikhao
        if (items.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            listCart.setVisibility(View.GONE);
            btnPurchase.setVisibility(View.GONE);
            btnClearCart.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            listCart.setVisibility(View.VISIBLE);
            btnPurchase.setVisibility(View.VISIBLE);
            btnClearCart.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}