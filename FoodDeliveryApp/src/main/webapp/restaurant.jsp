<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.model.Restaurant"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodFleet</title>
\   <link rel="stylesheet" href="restaurant.css">
</head>
<body>

	<!-- Navbar -->
	<nav class="navbar">
		<div class="logo">FoodFleet</div>

		<ul class="nav-links">
			<li><a href="#">Home</li>
			  <li><a href="login.html">Login</a></li>
    <li><a href="cart.jsp">Cart</a></li>
			
		</ul>

		<div class="nav-right">
			<input type="text" placeholder="Search: biryani, sushi, pizza..."
				class="search-box">
			<button class="order-btn">Order Now</button>
		</div>
	</nav>

	<!-- Hero Section -->
	<section class="hero">
		<h1>Discover restaurants you’ll love</h1>
		<p>20 handpicked options with ratings, ETA, description, and
			location.</p>

		<div class="filters">
			<button>Fast ETA</button>
			<button>Top Rated</button>
			<button>Cuisine: All</button>
			<button>Sort: Featured</button>
		</div>
	</section>

	<!-- Restaurant Grid -->
	<section class="restaurant-container">

		<%
		List<Restaurant> allRestaurants = (List<Restaurant>) request.getAttribute("allRestaurants");

		for (Restaurant restaurant : allRestaurants) {

          %>
          <a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>">
          <article class="card">
				<div class="media">
					<img src="<%=request.getContextPath()%>/<%=restaurant.getRestaurantImageUrl()%>">
					
					
					
					<span class="fav" aria-hidden="true">♡</span>
					<div class="badges">
						<span class="tag green"><%=restaurant.getEta() %></span> <span
							class="tag purple"><%=restaurant.getAddress() %></span>
					</div>
				</div>

				<div class="content">
					<div class="toprow">
						<h3 class="name"><%=restaurant.getName() %></h3>
						<span class="ratingPill">★ 4.6</span>
					</div>
					<p class="desc"><%=restaurant.getCuisineType() %></p>
					<div class="meta">
						<span>Free delivery</span>
					</div>

				</div>
			</article>
       </a>
			<%
		}
		%>






		







	</section>

</body>
</html>
