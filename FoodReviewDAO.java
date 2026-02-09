package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.model.FoodReview;
import com.mycompany.campusfoodsystem.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodReviewDAO {

    // Add a new review
    public void addReview(FoodReview review) {
        String sql = "INSERT INTO food_reviews (food_id, user_name, rating, comment, created_at) VALUES (?, ?, ?, ?, NOW())";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, review.getFoodId());
            ps.setString(2, review.getUserName());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getComment());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Fetch all reviews for a given food item, newest first
    public List<FoodReview> getReviewsByFoodId(int foodId) {
        List<FoodReview> reviews = new ArrayList<>();
        String sql = "SELECT * FROM food_reviews WHERE food_id = ? ORDER BY created_at DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, foodId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                FoodReview r = new FoodReview();
                r.setId(rs.getInt("id"));
                r.setFoodId(rs.getInt("food_id"));
                r.setUserName(rs.getString("user_name"));
                r.setRating(rs.getInt("rating"));
                r.setComment(rs.getString("comment"));
                r.setCreatedAt(rs.getTimestamp("created_at"));
                reviews.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reviews;
    }
}
