package com.example.dingcanxu;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvTitle = findViewById(R.id.tv_title);
        tvTitle.setText("网上订餐");

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, ShopListActivity.class);
            startActivity(intent);
            finish();
        }, 1500);
    }
}
