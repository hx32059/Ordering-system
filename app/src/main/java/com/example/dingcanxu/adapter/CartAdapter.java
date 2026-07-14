package com.example.dingcanxu.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcanxu.R;
import com.example.dingcanxu.model.CartItem;
import com.example.dingcanxu.util.CartManager;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private Context context;
    private List<CartItem> cartItems;
    private OnCartChangeListener listener;

    public interface OnCartChangeListener {
        void onCartChanged();
    }

    public CartAdapter(Context context, List<CartItem> cartItems, OnCartChangeListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        holder.tvName.setText(item.getMenuItem().getName());
        holder.tvShopName.setText(item.getShop().getName());
        holder.tvPrice.setText("¥" + String.format("%.2f", item.getTotalPrice()));
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));

        holder.btnAdd.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(item.getMenuItem(), item.getShop());
            notifyItemChanged(position);
            if (listener != null) listener.onCartChanged();
        });

        holder.btnMinus.setOnClickListener(v -> {
            CartManager.getInstance().removeFromCart(item.getMenuItem(), item.getShop());
            if (item.getQuantity() <= 0) {
                cartItems.remove(position);
                notifyItemRemoved(position);
            } else {
                notifyItemChanged(position);
            }
            if (listener != null) listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvShopName, tvPrice, tvQuantity;
        ImageView ivIcon;
        Button btnAdd, btnMinus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_cart_item_name);
            tvShopName = itemView.findViewById(R.id.tv_cart_shop_name);
            tvPrice = itemView.findViewById(R.id.tv_cart_item_price);
            tvQuantity = itemView.findViewById(R.id.tv_cart_quantity);
            ivIcon = itemView.findViewById(R.id.iv_cart_icon);
            btnAdd = itemView.findViewById(R.id.btn_cart_add);
            btnMinus = itemView.findViewById(R.id.btn_cart_minus);
        }
    }
}
