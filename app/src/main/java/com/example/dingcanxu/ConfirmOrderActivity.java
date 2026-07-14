package com.example.dingcanxu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcanxu.adapter.OrderItemAdapter;
import com.example.dingcanxu.model.CartItem;
import com.example.dingcanxu.util.CartManager;

import java.util.ArrayList;
import java.util.List;

public class ConfirmOrderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_order);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("确认订单");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        List<CartItem> cartItems = new ArrayList<>(CartManager.getInstance().getCartItems());

        // 订单列表
        RecyclerView rvOrderItems = findViewById(R.id.rv_order_items);
        rvOrderItems.setLayoutManager(new LinearLayoutManager(this));
        rvOrderItems.setAdapter(new OrderItemAdapter(this, cartItems));

        double subtotal = CartManager.getInstance().getTotalPrice();
        double deliveryFee = 5.0;
        double total = subtotal + deliveryFee;

        TextView tvSubtotal = findViewById(R.id.tv_subtotal);
        TextView tvDeliveryFee = findViewById(R.id.tv_delivery_fee);
        TextView tvTotal = findViewById(R.id.tv_total);
        TextView tvPayTotal = findViewById(R.id.tv_pay_total);

        tvSubtotal.setText("¥" + String.format("%.2f", subtotal));
        tvDeliveryFee.setText("¥" + String.format("%.2f", deliveryFee));
        tvTotal.setText("¥" + String.format("%.2f", total));
        tvPayTotal.setText("¥" + String.format("%.2f", total));

        Button btnPay = findViewById(R.id.btn_pay);
        btnPay.setOnClickListener(v -> {
            Intent intent = new Intent(ConfirmOrderActivity.this, PaymentActivity.class);
            intent.putExtra("total", total);
            startActivity(intent);
        });
    }
}
