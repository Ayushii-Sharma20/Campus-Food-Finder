package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.model.Canteen;
import com.mycompany.campusfoodsystem.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CanteenDAO {

    public List<Canteen> getAllCanteens() {
        List<Canteen> list = new ArrayList<>();
        String sql = "SELECT * FROM canteens";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Canteen c = new Canteen();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setLocation(rs.getString("location"));
                c.setDescription(rs.getString("description"));
                c.setImageUrl(rs.getString("image_url"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Canteen getCanteenById(int id) {
        Canteen c = null;
        String sql = "SELECT * FROM canteens WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Canteen();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setLocation(rs.getString("location"));
                c.setDescription(rs.getString("description"));
                c.setImageUrl(rs.getString("image_url"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return c;
    }
}
