package com.mycompany.campusfoodsystem.dao;

import com.mycompany.campusfoodsystem.model.Location;
import com.mycompany.campusfoodsystem.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LocationDAO {

    public List<Location> getAllLocations() {
        List<Location> locations = new ArrayList<>();
        String sql = "SELECT * FROM locations";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Location loc = new Location();
                loc.setLocationId(rs.getInt("location_id"));
                loc.setName(rs.getString("name"));
                loc.setLatitude(rs.getDouble("latitude"));
                loc.setLongitude(rs.getDouble("longitude"));
                loc.setReference(rs.getString("reference"));
                locations.add(loc);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return locations;
    }
}
