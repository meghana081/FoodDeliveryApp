package com.tap.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;   // ✅ CORRECT IMPORT
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_RESTAURANT =
            "INSERT INTO restaurants(name,admin_user_id,address,cuisine_type,rating,eta,restaurant_image_url,is_available) VALUES(?,?,?,?,?,?,?,?)";

    private static final String GET_RESTAURANT =
            "SELECT * FROM restaurants WHERE restaurant_id=?";

    private static final String UPDATE_RESTAURANT =
            "UPDATE restaurants SET name=?,address=?,cuisine_type=?,rating=?,eta=?,is_available=? WHERE restaurant_id=?";

    private static final String DELETE_RESTAURANT =
            "DELETE FROM restaurants WHERE restaurant_id=?";

    private static final String GETALL_RESTAURANT =
            "SELECT * FROM restaurants";

    @Override
    public int addRestaurant(Restaurant r) {   // ✅ FIXED
        int res = 0;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_RESTAURANT)) {

            pstmt.setString(1, r.getName());
            pstmt.setInt(2, r.getAdminUserId());
            pstmt.setString(3, r.getAddress());
            pstmt.setString(4, r.getCuisineType());
            pstmt.setDouble(5, r.getRating());
            pstmt.setInt(6, r.getEta());
            pstmt.setString(7, r.getRestaurantImageUrl());
            pstmt.setBoolean(8, r.isAvailable());

            res = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {   // ✅ FIXED
        Restaurant r = null;   // ✅ FIXED
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_RESTAURANT)) {

            pstmt.setInt(1, restaurantId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                r = new Restaurant(   // ✅ FIXED
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getInt("admin_user_id"),
                        rs.getString("address"),
                        rs.getString("cuisine_type"),
                        rs.getDouble("rating"),
                        rs.getInt("eta"),
                        rs.getString("restaurant_image_url"),
                        rs.getBoolean("is_available"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    @Override
    public void updateRestaurant(Restaurant r) {   // ✅ FIXED
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_RESTAURANT)) {

            pstmt.setString(1, r.getName());
            pstmt.setString(2, r.getAddress());
            pstmt.setString(3, r.getCuisineType());
            pstmt.setDouble(4, r.getRating());
            pstmt.setInt(5, r.getEta());
            pstmt.setBoolean(6, r.isAvailable());
            pstmt.setInt(7, r.getRestaurantId());

            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_RESTAURANT)) {

            pstmt.setInt(1, restaurantId);
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> getAllRestaurants() {   // ✅ FIXED
        List<Restaurant> allRestaurants = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GETALL_RESTAURANT)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Restaurant r = new Restaurant(   // ✅ FIXED
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getInt("admin_user_id"),
                        rs.getString("address"),
                        rs.getString("cuisine_type"),
                        rs.getDouble("rating"),
                        rs.getInt("eta"),
                        rs.getString("restaurant_image_url"),
                        rs.getBoolean("is_available"));

                allRestaurants.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return allRestaurants;
    }
}