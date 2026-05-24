<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">
<head>
<meta charset="UTF-8">
<title>Food Donation System</title>

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
}

/* Navbar */
.navbar {
    background: #2c3e50;
    padding: 15px 40px;
    color: white;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.navbar h2 {
    margin: 0;
}

.navbar a {
    color: white;
    margin: 0 15px;
    text-decoration: none;
    font-size: 16px;
}

.navbar a:hover {
    color: orange;
}

/* Hero Section */
.hero {
    background: url('https://images.unsplash.com/photo-1504674900247-0877df9cc836') no-repeat center/cover;
    height: 90vh;
    display: flex;
    justify-content: center;
    align-items: center;
    text-align: center;
    color: white;
}

.hero-content {
    background: rgba(0,0,0,0.5);
    padding: 30px;
    border-radius: 10px;
}

.hero h1 {
    font-size: 50px;
    margin-bottom: 10px;
}

.hero p {
    font-size: 20px;
}

.hero button {
    margin-top: 20px;
    padding: 12px 25px;
    font-size: 18px;
    border: none;
    background: orange;
    color: white;
    border-radius: 5px;
    cursor: pointer;
}

.hero button:hover {
    background: #e67e22;
}

/* Features Section */
.features {
    padding: 50px;
    text-align: center;
    background: #f4f4f4;
}

.features h2 {
    margin-bottom: 30px;
}

.card-container {
    display: flex;
    justify-content: center;
    flex-wrap: wrap;
}

.card {
    background: white;
    width: 250px;
    margin: 15px;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    transition: 0.3s;
}

.card:hover {
    transform: translateY(-10px);
    background: orange;
    color: white;
}

/* Footer */
.footer {
    background: #2c3e50;
    color: white;
    text-align: center;
    padding: 15px;
}
</style>

</head>
<body>

<!-- Navbar -->

<div class="navbar">
    <h2>🍱 Food Donation</h2>
    <div>
        <a href="#">Home</a>
        <a href="login.jsp">Login</a>
        <a href="register.jsp">Register</a>
    </div>
</div>

<!-- Hero Section -->

<div class="hero">
    <div class="hero-content">
        <h1>Save Food, Save Lives</h1>
        <p>Donate surplus food and help those in need</p>
        <button onclick="goToLogin()">Donate Now</button>
    </div>
</div>

<!-- Features Section -->

<div class="features">
    <h2>Our Services</h2>

```
<div class="card-container">

    <div class="card">
        <h3>🍲 Donate Food</h3>
        <p>Share your extra food with NGOs easily.</p>
    </div>

    <div class="card">
        <h3>📦 Request Food</h3>
        <p>NGOs can request food quickly and efficiently.</p>
    </div>

    <div class="card">
        <h3>🚚 Track Delivery</h3>
        <p>Track the status of food donations in real-time.</p>
    </div>

</div>
```

</div>

<!-- Footer -->

<div class="footer">
    <p>© 2026 Food Donation System | Developed by Krashika</p>
</div>

