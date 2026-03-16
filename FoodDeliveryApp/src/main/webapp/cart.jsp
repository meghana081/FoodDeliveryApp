<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>
</head>

<body style="font-family: Arial; background:#f5f5f5; margin:0; padding:20px;">

<h1 style="text-align:center;">Your Cart</h1>

<div class="cart-container" style="max-width:800px; margin:auto;">

<%
Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

if(cart != null && !cart.getItems().isEmpty()){

for(CartItem cartItem : cart.getItems().values()){
%>

<div style="background:white; padding:20px; margin-bottom:15px; border-radius:10px; box-shadow:0 2px 8px rgba(0,0,0,0.1);">

    <h3><%= cartItem.getName() %></h3>

    <p>Price: ₹<%= cartItem.getPrice() %></p>

    <p>Total: ₹<%= cartItem.getPrice() * cartItem.getQuantity() %></p>

    <div style="display:flex; align-items:center; gap:10px;">

        <!-- Increase -->
        <form action="cart" style="display:inline;">
            <input type="hidden" name="itemId" value="<%=cartItem.getItemId()%>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <input type="hidden" name="quantity" value="<%=cartItem.getQuantity()+1%>">
            <button style="padding:5px 10px;">+</button>
        </form>

        <span><%=cartItem.getQuantity()%></span>

        <!-- Decrease -->
        <form action="cart" style="display:inline;">
            <input type="hidden" name="itemId" value="<%=cartItem.getItemId()%>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <input type="hidden" name="quantity" value="<%=cartItem.getQuantity()-1%>">
            <button style="padding:5px 10px;"
            <% if(cartItem.getQuantity()==1){ %> disabled <% } %>>-</button>
        </form>

    </div>

    <!-- Remove -->
    <form action="cart" style="margin-top:10px;">
        <input type="hidden" name="itemId" value="<%=cartItem.getItemId()%>">
        <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
        <input type="hidden" name="action" value="delete">
        <button style="background:red; color:white; padding:6px 12px; border:none; border-radius:5px;">
            Remove
        </button>
    </form>

</div>

<%
}
%>

<div style="text-align:right; font-size:18px; font-weight:bold; margin-top:20px;">
Grand Total: ₹<%= cart.getTotalPrice() %>
</div>

<div style="text-align:center; margin-top:20px;">
<a href="menu?restaurantId=<%=restaurantId%>" 
   style="padding:10px 20px; background:#ff5722; color:white; text-decoration:none; border-radius:5px;">
   Add More Items
</a>
</div>

<form action="checkout.jsp" method="post" style="text-align:center; margin-top:20px;">
<input type="submit" value="Proceed to Checkout"
       style="padding:10px 20px; background:green; color:white; border:none; border-radius:5px;">
</form>

<%
} else {
%>

<p style="text-align:center; color:#757575;">Your cart is Empty</p>

<div style="text-align:center;">
<a href="restaurant" 
   style="padding:10px 20px; background:#ff5722; color:white; text-decoration:none; border-radius:5px;">
   Add Items
</a>
</div>

<%
}
%>

</div>
</body>
</html>