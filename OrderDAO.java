package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.util.DBUtil;
import com.mycompany.campusfoodsystem.model.FoodItem;

import java.sql.*;
import java.util.*;

public class OrderDAO {

    // Example: Get all orders for a user
    public List<Map<String, Object>> getOrdersByUser(int userId) {
        List<Map<String, Object>> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_time DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> order = new HashMap<>();
                order.put("id", rs.getInt("id"));
                order.put("food_name", rs.getString("food_name"));
                order.put("canteen_name", rs.getString("canteen_name"));
                order.put("price", rs.getDouble("price"));
                order.put("payment_method", rs.getString("payment_method"));
                order.put("status", rs.getString("status"));
                order.put("order_time", rs.getTimestamp("order_time"));
                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    // ✅ Recommendation function (simple collaborative filtering)
    public List<FoodItem> getRecommendedFoods(int userId, int limit) {
        List<FoodItem> recommended = new ArrayList<>();
        String sql = "SELECT DISTINCT f.* FROM food_items f " +
                     "JOIN orders o ON f.name = o.food_name " +
                     "WHERE o.user_id = ? ORDER BY RAND() LIMIT ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                FoodItem food = new FoodItem();
                food.setId(rs.getInt("id"));
                food.setCanteenId(rs.getInt("canteen_id"));
                food.setName(rs.getString("name"));
                food.setPrice(rs.getDouble("price"));
                food.setIngredients(rs.getString("ingredients"));
                food.setImageUrl(rs.getString("image_url"));
                food.setCategory(rs.getString("category"));
                recommended.add(food);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recommended;
    }

    // ✅ Place Order method — ensure this is INSIDE the class but OUTSIDE any other method
    public boolean placeOrder(int userId, String foodName, String canteen, double price, String paymentMethod) {
        String sql = "INSERT INTO orders (user_id, food_name, canteen_name, price, payment_method, status, order_time) " +
                     "VALUES (?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, foodName);
            ps.setString(3, canteen);
            ps.setDouble(4, price);
            ps.setString(5, paymentMethod);
            ps.setString(6, "Order Placed");

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
