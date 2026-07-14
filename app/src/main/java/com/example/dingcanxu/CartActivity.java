package com.example.dingcanxu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcanxu.adapter.CartAdapter;
import com.example.dingcanxu.model.CartItem;
import com.example.dingcanxu.util.CartManager;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCart;
    private TextView tvEmptyCart, tvTotalPrice;
    private LinearLayout bottomBar;
    private CartAdapter adapter;
    private List<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("购物车");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        rvCart = findViewById(R.id.rv_cart);
        tvEmptyCart = findViewById(R.id.tv_empty_cart);
        tvTotalPrice = findViewById(R.id.tv_total_price);
        bottomBar = findViewById(R.id.bottom_bar);
        Button btnCheckout = findViewById(R.id.btn_checkout);

        rvCart.setLayoutManager(new LinearLayoutManager(this));

        cartItems = new ArrayList<>(CartManager.getInstance().getCartItems());
        adapter = new CartAdapter(this, cartItems, this::updateUI);
        rvCart.setAdapter(adapter);

        btnCheckout.setOnClickListener(v -> {
            if (!CartManager.getInstance().isEmpty()) {
                Intent intent = new Intent(CartActivity.this, ConfirmOrderActivity.class);
                startActivity(intent);
            }
        });

        updateUI();
    }

    private void updateUI() {
        cartItems.clear();
        cartItems.addAll(CartManager.getInstance().getCartItems());
        adapter.notifyDataSetChanged();

        if (CartManager.getInstance().isEmpty()) {
            rvCart.setVisibility(View.GONE);
            tvEmptyCart.setVisibility(View.VISIBLE);
            bottomBar.setVisibility(View.GONE);
        } else {
            rvCart.setVisibility(View.VISIBLE);
            tvEmptyCart.setVisibility(View.GONE);
            bottomBar.setVisibility(View.VISIBLE);
            tvTotalPrice.setText("¥" + String.format("%.2f", CartManager.getInstance().getTotalPrice()));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }
}
