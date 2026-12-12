package com.example.suffasoftwareandtech;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listProducts;
    TabLayout tabLayout;

    ArrayList<Product> currentList;
    ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.app_name);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Step 4: AdapterView ka reference
        listProducts = findViewById(R.id.listProducts);
        tabLayout = findViewById(R.id.tabLayout);

        // Tabs add karna
        tabLayout.addTab(tabLayout.newTab().setText(R.string.tab_laptops));
        tabLayout.addTab(tabLayout.newTab().setText(R.string.tab_mobiles));

        // Home se aaya hua tab (0 = Laptops, 1 = Mobiles)
        int startTab = getIntent().getIntExtra("tab", 0);
        showProducts(startTab);
        tabLayout.getTabAt(startTab).select();

        // Tab badalne par list badlo
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                showProducts(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        // Step 6: Item click listener
        listProducts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Product p = currentList.get(position);
                Toast.makeText(MainActivity.this,
                        p.getName() + " - " + p.getPrice(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Context menu (long-press)
        registerForContextMenu(listProducts);
    }

    // position 0 = Laptops, 1 = Mobiles
    private void showProducts(int position) {
        // Step 2: Data source
        if (position == 0) {
            currentList = ProductData.getLaptops();
        } else {
            currentList = ProductData.getMobiles();
        }

        // Step 3 aur 5: Adapter banao aur ListView par lagao
        adapter = new ProductAdapter(this, currentList);
        listProducts.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // ---------- Options Menu (3 dots) ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_home) {
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.action_cart) {
            startActivity(new Intent(MainActivity.this, CartActivity.class));
            return true;
        } else if (id == R.id.action_account) {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
            return true;
        } else if (id == R.id.action_logout) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // ---------- Context Menu (long-press) ----------
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position = info.position;
        Product p = currentList.get(position);

        int id = item.getItemId();

        if (id == R.id.ctx_view) {
            Toast.makeText(this,
                    p.getName() + "\n" + p.getDetails() + "\n" + p.getPrice(),
                    Toast.LENGTH_LONG).show();
            return true;
        } else if (id == R.id.ctx_delete) {
            currentList.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, p.getName() + " deleted", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}