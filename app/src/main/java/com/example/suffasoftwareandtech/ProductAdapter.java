package com.example.suffasoftwareandtech;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {

    Context context;
    ArrayList<Product> products;

    public ProductAdapter(Context context, ArrayList<Product> products) {
        this.context = context;
        this.products = products;
    }

    @Override
    public int getCount() {
        return products.size();
    }

    @Override
    public Object getItem(int position) {
        return products.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        }

        final Product product = products.get(position);

        ImageView imgProduct = convertView.findViewById(R.id.imgProduct);
        TextView tvName = convertView.findViewById(R.id.tvName);
        TextView tvDetails = convertView.findViewById(R.id.tvDetails);
        TextView tvPrice = convertView.findViewById(R.id.tvPrice);
        TextView tvMore = convertView.findViewById(R.id.tvMore);

        tvName.setText(product.getName());
        tvDetails.setText(product.getDetails());
        tvPrice.setText(product.getPrice());

        // Placeholder icon: Laptop ya Mobile ke hisaab se
        if (product.getCategory().equals("Laptop")) {
            imgProduct.setImageResource(R.drawable.ic_laptop);
        } else {
            imgProduct.setImageResource(R.drawable.ic_mobile);
        }

        // Popup Menu: ⋮ button par click
        tvMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(context, v);
                popup.getMenuInflater().inflate(R.menu.menu_popup, popup.getMenu());

                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();

                        if (id == R.id.pop_view) {
                            Toast.makeText(context,
                                    product.getName() + "\n" + product.getDetails() + "\n" + product.getPrice(),
                                    Toast.LENGTH_LONG).show();
                            return true;
                        } else if (id == R.id.pop_add_cart) {
                            CartData.addToCart(product);
                            Toast.makeText(context,
                                    product.getName() + " added to cart",
                                    Toast.LENGTH_SHORT).show();
                            return true;
                        }
                        return false;
                    }
                });

                popup.show();
            }
        });

        return convertView;
    }
}