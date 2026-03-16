package com.tap.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrdersDAO;
import com.tap.model.Orders;
import com.tap.util.DBConnection;

public class OrdersDAOImpl implements OrdersDAO {

    private static final String INSERT_ORDER =
            "INSERT INTO orders(user_id, restaurant_id, total_amount, order_date, address, payment_method, status) VALUES(?,?,?,?,?,?,?)";

    private static final String GET_ORDER_BY_ID =
            "SELECT * FROM orders WHERE order_id=?";

    private static final String UPDATE_ORDER =
            "UPDATE orders SET total_amount=?, address=?, payment_method=?, status=? WHERE order_id=?";

    private static final String DELETE_ORDER =
            "DELETE FROM orders WHERE order_id=?";

    private static final String GETALL_ORDERS =
            "SELECT * FROM orders";

    // ✅ ADD ORDER (returns generated order_id)
    @Override
    public int addOrder(Orders order) {

        int orderId = 0;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(INSERT_ORDER, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setTimestamp(4, order.getOrderDate());
            pstmt.setString(5, order.getAddress());
            pstmt.setString(6, order.getPaymentMethod());
            pstmt.setString(7, order.getStatus());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating order failed, no rows affected.");
            }

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    orderId = generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating order failed, no ID obtained.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error adding order", e);
        }

        return orderId;
    }

    // ✅ GET ORDER BY ID
    @Override
    public Orders getOrder(int orderId) {

        Orders order = null;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(GET_ORDER_BY_ID)) {

            pstmt.setInt(1, orderId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                order = new Orders(
                        rs.getInt("order_id"),
                        rs.getInt("user_id"),
                        rs.getInt("restaurant_id"),
                        rs.getTimestamp("order_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("address"),
                        rs.getString("status"),
                        rs.getString("payment_method")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return order;
    }

    // ✅ UPDATE ORDER
    @Override
    public void updateOrder(Orders order) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(UPDATE_ORDER)) {

            pstmt.setDouble(1, order.getTotalAmount());
            pstmt.setString(2, order.getAddress());
            pstmt.setString(3, order.getPaymentMethod());
            pstmt.setString(4, order.getStatus());
            pstmt.setInt(5, order.getOrderId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ DELETE ORDER
    @Override
    public void deleteOrder(int orderId) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(DELETE_ORDER)) {

            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ GET ALL ORDERS
    @Override
    public List<Orders> getAllOrders() {

        List<Orders> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(GETALL_ORDERS)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Orders order = new Orders(
                        rs.getInt("order_id"),
                        rs.getInt("user_id"),
                        rs.getInt("restaurant_id"),
                        rs.getTimestamp("order_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("address"),
                        rs.getString("status"),
                        rs.getString("payment_method")
                );

                list.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}