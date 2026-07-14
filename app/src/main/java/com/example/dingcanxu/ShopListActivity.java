package com.example.dingcanxu;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcanxu.adapter.ShopAdapter;
import com.example.dingcanxu.model.Shop;
import com.example.dingcanxu.util.DataHelper;

import java.util.List;

public class ShopListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_list);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("网上订餐");
        }

        RecyclerView rvShops = findViewById(R.id.rv_shops);
        rvShops.setLayoutManager(new LinearLayoutManager(this));

        List<Shop> shops = DataHelper.getShops();
        ShopAdapter adapter = new ShopAdapter(this, shops, shop -> {
            Intent intent = new Intent(ShopListActivity.this, ShopDetailActivity.class);
            intent.putExtra("shop", shop);
            startActivity(intent);
        });
        rvShops.setAdapter(adapter);
    }
}
