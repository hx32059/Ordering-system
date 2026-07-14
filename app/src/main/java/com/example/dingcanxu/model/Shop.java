package com.example.dingcanxu.model;

import java.io.Serializable;
import java.util.List;

public class Shop implements Serializable {
    private int id;
    private String name;
    private String address;
    private String phone;
    private String description;
    private String image;
    private double rating;
    private List<MenuItem> menuItems;

    public Shop() {}

    public Shop(int id, String name, String address, String phone, String description, String image, double rating, List<MenuItem> menuItems) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.description = description;
        this.image = image;
        this.rating = rating;
        this.menuItems = menuItems;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public List<MenuItem> getMenuItems() { return menuItems; }
    public void setMenuItems(List<MenuItem> menuItems) { this.menuItems = menuItems; }
}
