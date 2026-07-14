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

import com.example.dingcanxu.adapter.MenuItemAdapter;
import com.example.dingcanxu.model.Shop;
import com.example.dingcanxu.util.CartManager;

public class ShopDetailActivity extends AppCompatActivity {

    private Shop shop;
    private TextView tvCartCount, tvCartTotal;
    private LinearLayout cartBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_detail);

        shop = (Shop) getIntent().getSerializableExtra("shop");
        if (shop == null) {
            finish();
            return;
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("店铺详情");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // 显示店铺信息
        TextView tvName = findViewById(R.id.tv_shop_name);
        TextView tvDesc = findViewById(R.id.tv_shop_description);
        TextView tvAddress = findViewById(R.id.tv_shop_address);
        TextView tvPhone = findViewById(R.id.tv_shop_phone);
        TextView tvRating = findViewById(R.id.tv_shop_rating);

        tvName.setText(shop.getName());
        tvDesc.setText(shop.getDescription());
        tvAddress.setText("地址：" + shop.getAddress());
        tvPhone.setText("电话：" + shop.getPhone());
        tvRating.setText("★ " + shop.getRating() + " 分");

        // 菜单列表
        RecyclerView rvMenu = findViewById(R.id.rv_menu);
        rvMenu.setLayoutManager(new LinearLayoutManager(this));

        cartBar = findViewById(R.id.cart_bar);
        tvCartCount = findViewById(R.id.tv_cart_count);
        tvCartTotal = findViewById(R.id.tv_cart_total);
        Button btnGoCart = findViewById(R.id.btn_go_cart);

        MenuItemAdapter adapter = new MenuItemAdapter(this, shop.getMenuItems(), shop, this::updateCartBar);
        rvMenu.setAdapter(adapter);

        btnGoCart.setOnClickListener(v -> {
            Intent intent = new Intent(ShopDetailActivity.this, CartActivity.class);
            startActivity(intent);
        });

        updateCartBar();
    }

    private void updateCartBar() {
        CartManager cart = CartManager.getInstance();
        int count = cart.getTotalCount();
        if (count > 0) {
            cartBar.setVisibility(View.VISIBLE);
            tvCartCount.setText("已选 " + count + " 件商品");
            tvCartTotal.setText("¥" + String.format("%.2f", cart.getTotalPrice()));
        } else {
            cartBar.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBar();
    }
}
