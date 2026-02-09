package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.model.MenuItem;
import com.mycompany.campusfoodsystem.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemDAO {

    public List<MenuItem> getMenuByCanteenId(int canteenId) {
        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE canteen_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, canteenId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                MenuItem m = new MenuItem();
                m.setId(rs.getInt("id"));
                m.setCanteenId(rs.getInt("canteen_id"));
                m.setName(rs.getString("name"));
                m.setPrice(rs.getDouble("price"));
                m.setCategory(rs.getString("category"));
                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }}


