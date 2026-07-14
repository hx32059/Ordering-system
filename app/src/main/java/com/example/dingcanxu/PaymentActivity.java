package com.example.dingcanxu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.dingcanxu.util.CartManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("支付");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        double total = getIntent().getDoubleExtra("total", 0);

        TextView tvPayAmount = findViewById(R.id.tv_pay_amount);
        TextView tvOrderNo = findViewById(R.id.tv_order_no);
        Button btnPayDone = findViewById(R.id.btn_pay_done);

        tvPayAmount.setText("¥" + String.format("%.2f", total));

        // 生成订单号
        String orderNo = "DC" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA).format(new Date());
        tvOrderNo.setText("订单号：" + orderNo);

        btnPayDone.setOnClickListener(v -> {
            Toast.makeText(this, "支付成功！感谢您的订购！", Toast.LENGTH_LONG).show();
            CartManager.getInstance().clearCart();
            finish();
        });
    }
}
