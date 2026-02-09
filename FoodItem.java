package com.mycompany.campusfoodsystem.model;

public class FoodItem {
    private int id;
    private int canteenId;
    private String name;
    private double price;
    private String ingredients;
    private String availability; // "Available" or "Sold Out"
    private String imageUrl;
    private String category;
  //  private String description;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCanteenId() { return canteenId; }
    public void setCanteenId(int canteenId) { this.canteenId = canteenId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
       
    }
  //  public String getDescription(){
  //      return description;}
  //  public void setdescription(String description)
  //  {
  //      this.description=description;
    }


