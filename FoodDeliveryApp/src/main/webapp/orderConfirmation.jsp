
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation</title>

<style>

body {
    margin: 0;
    font-family: Arial, Helvetica, sans-serif;
    background-color: #f8f8f8;
}

/* Navbar */
.navbar {
    background-color: #ff4d4d;
    padding: 15px 40px;
    color: white;
    font-size: 20px;
    font-weight: bold;
}

/* Center Container */
.container {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 85vh;
}

/* Confirmation Card */
.card {
    background-color: white;
    padding: 40px;
    width: 450px;
    text-align: center;
    border-radius: 12px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
}

/* Success Icon */
.success-icon {
    font-size: 70px;
    color: #28a745;
    margin-bottom: 20px;
}

/* Title */
.card h2 {
    margin: 10px 0;
    color: #333;
}

/* Message */
.card p {
    color: #666;
    font-size: 16px;
    margin-bottom: 30px;
}

/* Button */
.btn {
    display: inline-block;
    padding: 12px 25px;
    background-color: #ff4d4d;
    color: white;
    text-decoration: none;
    border-radius: 6px;
    font-size: 15px;
    transition: 0.3s;
}

.btn:hover {
    background-color: #e60000;
}

</style>

</head>
<body>

<div class="navbar">
    🍽️ TapFoods - Order Confirmation
</div>

<div class="container">
    <div class="card">
        <div class="success-icon">✔</div>
        
        <h2>Order Placed Successfully!</h2>
        
        <p>
            Thank you for ordering with us.<br>
            Your delicious food is being prepared 🍕<br><br>
            Estimated delivery time: <b>30-40 minutes</b>
        </p>
        
        <a href="home.jsp" class="btn">Back to Home</a>
    </div>
</div>

</body>
</html>