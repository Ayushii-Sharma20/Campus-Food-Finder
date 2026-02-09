package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.model.FoodItem;
import com.mycompany.campusfoodsystem.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodItemDAO {

    // Get items by canteen
    public List<FoodItem> getItemsByCanteenId(int canteenId) {
        List<FoodItem> items = new ArrayList<>();
        String sql = "SELECT * FROM food_items WHERE canteen_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, canteenId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
              //  System.out.println("Fetched item: " + item.getName() + " for canteen ID: " + canteenId);

                FoodItem item = new FoodItem();
                item.setId(rs.getInt("id"));
                item.setCanteenId(rs.getInt("canteen_id"));
                item.setName(rs.getString("name") != null ? rs.getString("name") : "Unnamed Item");
                item.setPrice(rs.getDouble("price"));
                item.setIngredients(rs.getString("ingredients") != null ? rs.getString("ingredients") : "");
                item.setImageUrl(rs.getString("image_url") != null ? rs.getString("image_url") : "default.jpg");
                item.setCategory(rs.getString("category") != null ? rs.getString("category") : "all");
               item.setAvailability(rs.getString("available") != null ? rs.getString("available") : "Available");

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    // Get all food items (needed for menu page)
    public List<FoodItem> getAllFoodItems() {
        List<FoodItem> items = new ArrayList<>();
        String sql = "SELECT * FROM food_items";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FoodItem item = new FoodItem();
                item.setId(rs.getInt("id"));
                item.setCanteenId(rs.getInt("canteen_id"));
                item.setName(rs.getString("name") != null ? rs.getString("name") : "Unnamed Item");
                item.setPrice(rs.getDouble("price"));
                item.setIngredients(rs.getString("ingredients") != null ? rs.getString("ingredients") : "");
                item.setImageUrl(rs.getString("image_url") != null ? rs.getString("image_url") : "default.jpg");
                item.setCategory(rs.getString("category") != null ? rs.getString("category") : "all");
                item.setAvailability(rs.getString("available") != null ? rs.getString("available") : "Available");

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }
}
