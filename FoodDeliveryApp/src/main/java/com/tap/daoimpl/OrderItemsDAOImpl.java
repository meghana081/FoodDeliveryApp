package com.tap.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemsDAO;
import com.tap.model.OrderItems;
import com.tap.util.DBConnection;

public class OrderItemsDAOImpl implements OrderItemsDAO {

	private static final String INSERT_ORDER_ITEM =
			"INSERT INTO order_items(order_id,menu_id,quantity,total_price) VALUES(?,?,?,?)";

	private static final String GET_ORDER_ITEM =
			"SELECT * FROM order_items WHERE order_item_id=?";

	private static final String UPDATE_ORDER_ITEM =
			"UPDATE order_items SET quantity=?,total_price=? WHERE order_item_id=?";

	private static final String DELETE_ORDER_ITEM =
			"DELETE FROM order_items WHERE order_item_id=?";

	private static final String GETALL_ORDER_ITEMS =
			"SELECT * FROM order_items";

	@Override
	public int addOrderItem(OrderItems item) {

		int res = 0;

		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement pstmt = connection.prepareStatement(INSERT_ORDER_ITEM)) {

			pstmt.setInt(1, item.getOrderId());
			pstmt.setInt(2, item.getMenuId());
			pstmt.setInt(3, item.getQuantity());
			pstmt.setDouble(4, item.getTotalPrice());

			res = pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res;
	}

	@Override
	public OrderItems getOrderItem(int orderItemId) {

		OrderItems item = null;

		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement pstmt = connection.prepareStatement(GET_ORDER_ITEM)) {

			pstmt.setInt(1, orderItemId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				item = new OrderItems(
						rs.getInt("order_item_id"),
						rs.getInt("order_id"),
						rs.getInt("menu_id"),
						rs.getInt("quantity"),
						rs.getDouble("total_price"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return item;
	}

	@Override
	public void updateOrderItem(OrderItems item) {

		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement pstmt = connection.prepareStatement(UPDATE_ORDER_ITEM)) {

			pstmt.setInt(1, item.getQuantity());
			pstmt.setDouble(2, item.getTotalPrice());
			pstmt.setInt(3, item.getOrderItemId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrderItem(int orderItemId) {

		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement pstmt = connection.prepareStatement(DELETE_ORDER_ITEM)) {

			pstmt.setInt(1, orderItemId);
			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<OrderItems> getAllOrderItems() {

		List<OrderItems> list = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement pstmt = connection.prepareStatement(GETALL_ORDER_ITEMS)) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				OrderItems item = new OrderItems(
						rs.getInt("order_item_id"),
						rs.getInt("order_id"),
						rs.getInt("menu_id"),
						rs.getInt("quantity"),
						rs.getDouble("total_price"));

				list.add(item);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}
}