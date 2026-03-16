package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoimpl.OrderItemsDAOImpl;
import com.tap.daoimpl.OrdersDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.OrderItems;
import com.tap.model.Orders;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
 @WebServlert("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Cart cart = (Cart) session.getAttribute("cart");
        User user = (User) session.getAttribute("User");

        Integer restaurantIdObj = (Integer) session.getAttribute("oldRestaurantId");

        String address = req.getParameter("address");
        String paymentMethod = req.getParameter("paymentMethod");

        // 🔴 If user not logged in
        if (user == null) {
            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.forward(req, res);
            return; // IMPORTANT
        }

        // 🔴 If cart empty
        if (cart == null || cart.getItems().isEmpty() || restaurantIdObj == null) {
            res.sendRedirect("cart.jsp");
            return;
        }

        int restaurantId = restaurantIdObj;

        // ✅ Create Order
        Orders orders = new Orders();
        orders.setUserId(user.getUserId());
        orders.setRestaurantId(restaurantId);
        orders.setOrderDate(new Timestamp(System.currentTimeMillis()));
        orders.setAddress(address);
        orders.setStatus("Pending");
        orders.setPaymentMethod(paymentMethod);

        // ✅ Calculate total amount
        double totalAmount = 0.0;

        for (CartItem item : cart.getItems().values()) {
            totalAmount += item.getQuantity() * item.getPrice();
        }

        orders.setTotalAmount(totalAmount);

        // ✅ Save Order and get generated orderId
        OrdersDAOImpl ordersDAOImpl = new OrdersDAOImpl();
        int orderId = ordersDAOImpl.addOrder(orders);

        // ✅ Insert Order Items
        OrderItemsDAOImpl orderItemsDAOImpl = new OrderItemsDAOImpl();

        for (CartItem item : cart.getItems().values()) {

            OrderItems orderItems = new OrderItems();

            orderItems.setOrderId(orderId);
            orderItems.setMenuId(item.getItemId());
            orderItems.setQuantity(item.getQuantity());
            orderItems.setItemTotal(item.getQuantity() * item.getPrice());

            orderItemsDAOImpl.addOrderItem(orderItems);
        }

        // ✅ Clear session
        session.removeAttribute("cart");
        session.removeAttribute("oldRestaurantId");

        // ✅ Redirect to confirmation page
        res.sendRedirect("orderConfirmation.jsp");
    }
}