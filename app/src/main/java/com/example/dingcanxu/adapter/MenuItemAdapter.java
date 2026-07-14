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
import com.example.dingcanxu.model.MenuItem;
import com.example.dingcanxu.model.Shop;
import com.example.dingcanxu.util.CartManager;

import java.util.List;

public class MenuItemAdapter extends RecyclerView.Adapter<MenuItemAdapter.ViewHolder> {

    private Context context;
    private List<MenuItem> menuItems;
    private Shop shop;
    private OnQuantityChangeListener listener;

    public interface OnQuantityChangeListener {
        void onQuantityChanged();
    }

    public MenuItemAdapter(Context context, List<MenuItem> menuItems, Shop shop, OnQuantityChangeListener listener) {
        this.context = context;
        this.menuItems = menuItems;
        this.shop = shop;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MenuItem item = menuItems.get(position);
        holder.tvName.setText(item.getName());
        holder.tvDesc.setText(item.getDescription());
        holder.tvPrice.setText("¥" + String.format("%.2f", item.getPrice()));

        // 从购物车获取当前数量
        int qty = getQuantityInCart(item);
        holder.tvQuantity.setText(String.valueOf(qty));
        holder.tvQuantity.setVisibility(qty > 0 ? View.VISIBLE : View.INVISIBLE);

        holder.btnAdd.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(item, shop);
            holder.tvQuantity.setText(String.valueOf(getQuantityInCart(item)));
            holder.tvQuantity.setVisibility(View.VISIBLE);
            if (listener != null) listener.onQuantityChanged();
        });

        holder.btnMinus.setOnClickListener(v -> {
            if (getQuantityInCart(item) > 0) {
                CartManager.getInstance().removeFromCart(item, shop);
                int newQty = getQuantityInCart(item);
                holder.tvQuantity.setText(String.valueOf(newQty));
                holder.tvQuantity.setVisibility(newQty > 0 ? View.VISIBLE : View.INVISIBLE);
                if (listener != null) listener.onQuantityChanged();
            }
        });
    }

    private int getQuantityInCart(MenuItem item) {
        for (com.example.dingcanxu.model.CartItem cartItem : CartManager.getInstance().getCartItems()) {
            if (cartItem.getMenuItem().getId() == item.getId()
                    && cartItem.getShop().getId() == shop.getId()) {
                return cartItem.getQuantity();
            }
        }
        return 0;
    }

    @Override
    public int getItemCount() {
        return menuItems.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDesc, tvPrice, tvQuantity;
        ImageView ivIcon;
        Button btnAdd, btnMinus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_menu_name);
            tvDesc = itemView.findViewById(R.id.tv_menu_desc);
            tvPrice = itemView.findViewById(R.id.tv_menu_price);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            ivIcon = itemView.findViewById(R.id.iv_menu_icon);
            btnAdd = itemView.findViewById(R.id.btn_add);
            btnMinus = itemView.findViewById(R.id.btn_minus);
        }
    }
}
