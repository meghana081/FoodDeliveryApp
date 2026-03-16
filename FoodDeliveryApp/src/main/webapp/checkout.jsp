<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
body{
    margin:0;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg,#ff4e50,#fc913a);
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    background:white;
    padding:30px;
    width:400px;
    border-radius:12px;
    box-shadow:0 10px 25px rgba(0,0,0,0.2);
}

h2{
    text-align:center;
    margin-bottom:20px;
    color:#333;
}

form{
    display:flex;
    flex-direction:column;
}

label{
    margin-bottom:5px;
    font-weight:bold;
}

textarea, select{
    padding:10px;
    border-radius:8px;
    border:1px solid #ccc;
    margin-bottom:15px;
}

textarea{
    resize:none;
    height:80px;
}

input[type="submit"]{
    padding:12px;
    background:#ff4e50;
    color:white;
    border:none;
    border-radius:8px;
    font-size:16px;
    cursor:pointer;
    transition:0.3s;
}

input[type="submit"]:hover{
    background:#e63e40;
}
</style>

</head>
<body>

<div class="container">
<h2>Checkout</h2>

<form action="checkout" method="post">
<label for="address">Delivery Address</label>
<textarea id="address" name="address" required></textarea>

<label for="paymentMethod">Payment Method</label>
<select name="paymentMethod" id="paymentMethod" required>
<option value="Credit Card">Credit Card</option>
<option value="Debit Card">Debit Card</option>
<option value="Cash on Delivery">Cash on Delivery</option>
</select>

<input type="submit" value="Place Order">
</form>

</div> 
</body>
</html>