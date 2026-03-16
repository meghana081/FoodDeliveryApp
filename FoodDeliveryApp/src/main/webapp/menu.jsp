<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FoodFleet - Menu</title>
    <link rel="stylesheet" href="menu.css">
</head>
<body>

    <header class="navbar">
        <div class="logo">FoodFleet</div>
        <ul class="nav-links">
            <li>Home</li>
            <a href="cart.jsp"><li>Cart</li></a>
            <li>Profile</li>
        </ul>
    </header>

    <section class="menu-container">
    
    <%
       List<Menu> allMenusByRestaurant=(List<Menu>)request.getAttribute("allMenusByRestaurant");
    for(Menu menu:allMenusByRestaurant){
    	 %> <div class="menu-card">
         <img src="<%=request.getContextPath()%>/<%=menu.getImageUrl()%>">
          <div class="menu-content">
              <h3 class="name"><%=menu.getMenuName() %></h3>
              <p class=>Authentic dum biryani with aromatic basmati rice.</p>
              <div class="menu-info">
                  <span class="price">₹<%=menu.getPrice() %></span>
                  <span class="rating">★<%=menu.getRating() %> </span>
                  <p class="desc"><%=menu.getMenuName() %></p>
              </div>
              
             <div clas="cta">
             
             
             <form action="cart">
             <input type="hidden" name="itemId" value="<%=menu.getMenuId() %>">
             <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId() %>" >
             <input type="hidden" name="quantity" value="1">
             <input type="hidden" name="action" value="add">
             <input type="submit" value="Add To Cart">
             </form>
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
              
              </div>
          </div>
      </div>

    	<%
    }
       %>
    

      
      
        


    

    </section>

</body>
</html>