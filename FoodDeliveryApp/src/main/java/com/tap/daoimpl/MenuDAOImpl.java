package com.tap.daoimpl;

import java.sql.*;
import java.util.*;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String INSERT_MENU =
			"INSERT INTO menu(restaurant_id,menu_name,description,price,rating,image_url,type,is_available) VALUES(?,?,?,?,?,?,?,?)";

	private static final String GET_MENU =
			"SELECT * FROM menu WHERE menu_id=?";

	private static final String UPDATE_MENU =
			"UPDATE menu SET menu_name=?,description=?,price=?,rating=?,is_available=? WHERE menu_id=?";

	private static final String DELETE_MENU =
			"DELETE FROM menu WHERE menu_id=?";

	private static final String GETALL_MENU =
			"SELECT * FROM menu";
	private static final String GET_MENUS_BY_RESTAURANT =
	        "SELECT * FROM menu WHERE restaurant_id=?";

	@Override
	public int addMenu(Menu m) {
		int res = 0;
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(INSERT_MENU)) {

			pstmt.setInt(1, m.getRestaurantId());
			pstmt.setString(2, m.getMenuName());
			pstmt.setString(3, m.getDescription());
			pstmt.setDouble(4, m.getPrice());
			pstmt.setDouble(5, m.getRating());
			pstmt.setString(6, m.getImageUrl());
			pstmt.setString(7, m.getType());
			pstmt.setBoolean(8, m.isAvailable());

			res = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Menu getMenu(int menuId) {
		Menu m = null;

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(GET_MENU)) {

			pstmt.setInt(1, menuId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				m = new Menu(
						rs.getInt("menu_id"),
						rs.getInt("restaurant_id"),
						rs.getString("menu_name"),
						rs.getString("description"),
						rs.getDouble("price"),
						rs.getDouble("rating"),
						rs.getString("image_url"),
						rs.getString("type"),
						rs.getBoolean("is_available"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return m;
	}

	
	
	
	
	@Override
	public List<Menu> getAllMenusByRestaurant(int restaurantId) {

	    List<Menu> list = new ArrayList<>();

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement pstmt =
	                 con.prepareStatement(GET_MENUS_BY_RESTAURANT)) {

	        pstmt.setInt(1, restaurantId);

	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {

	            Menu m = new Menu(
	                    rs.getInt("menu_id"),
	                    rs.getInt("restaurant_id"),
	                    rs.getString("menu_name"),
	                    rs.getString("description"),
	                    rs.getDouble("price"),
	                    rs.getDouble("rating"),
	                    rs.getString("image_url"),
	                    rs.getString("type"),
	                    rs.getBoolean("is_available")
	            );

	            list.add(m);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void updateMenu(Menu m) {
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(UPDATE_MENU)) {

			pstmt.setString(1, m.getMenuName());
			pstmt.setString(2, m.getDescription());
			pstmt.setDouble(3, m.getPrice());
			pstmt.setDouble(4, m.getRating());
			pstmt.setBoolean(5, m.isAvailable());
			pstmt.setInt(6, m.getMenuId());

			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteMenu(int menuId) {
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(DELETE_MENU)) {

			pstmt.setInt(1, menuId);
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Menu> getAllMenus() {
		List<Menu> list = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(GETALL_MENU)) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				Menu m = new Menu(
						rs.getInt("menu_id"),
						rs.getInt("restaurant_id"),
						rs.getString("menu_name"),
						rs.getString("description"),
						rs.getDouble("price"),
						rs.getDouble("rating"),
						rs.getString("image_url"),
						rs.getString("type"),
						rs.getBoolean("is_available"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}