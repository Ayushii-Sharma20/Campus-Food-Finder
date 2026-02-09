package com.mycompany.campusfoodsystem.model;

//package com.mycompany.campusfoodsystem.model;

//package com.mycompany.campusfoodsystem.model;

import java.sql.Timestamp;

public class Order {
    private int orderId;
    private int userId;
    private int foodId;
    private int locationId;
    private double price;
    private String status;
    private Timestamp pickupTime;

    // --- Getters and Setters ---
    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getFoodId() {
        return foodId;
    }
    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public int getLocationId() {
        return locationId;
    }
    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getPickupTime() {
        return pickupTime;
    }
    public void setPickupTime(Timestamp pickupTime) {
        this.pickupTime = pickupTime;
    }
}
