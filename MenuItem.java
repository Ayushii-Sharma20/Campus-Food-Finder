package com.mycompany.campusfoodsystem.model;

public class MenuItem {
    private int id;
    private int canteenId;
    private String name;
    private double price;
    private String category;

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCanteenId() { return canteenId; }
    public void setCanteenId(int canteenId) { this.canteenId = canteenId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
