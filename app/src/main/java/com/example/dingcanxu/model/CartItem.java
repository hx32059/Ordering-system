package com.example.dingcanxu.model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private MenuItem menuItem;
    private Shop shop;
    private int quantity;

    public CartItem() {}

    public CartItem(MenuItem menuItem, Shop shop, int quantity) {
        this.menuItem = menuItem;
        this.shop = shop;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }

    public Shop getShop() { return shop; }
    public void setShop(Shop shop) { this.shop = shop; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() {
        return menuItem.getPrice() * quantity;
    }
}
