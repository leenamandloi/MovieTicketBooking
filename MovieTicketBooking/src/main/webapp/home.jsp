
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.moviebooking.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Movie Booking Dashboard</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #e8f0f8;
        text-align: center;
        padding: 50px;
    }

    .container {
        background: white;
        width: 450px;
        margin: auto;
        padding: 35px;
        border-radius: 12px;
        box-shadow: 0 0 10px gray;
    }

    h1 {
        color: #333;
    }

    p {
        font-size: 18px;
    }

    a {
        display: block;
        margin: 20px;
        padding: 14px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 6px;
    }

    a:hover {
        background-color: #0056b3;
    }
</style>
</head>

<body>

<div class="container">

    <h1>Welcome to Movie Ticket Booking!</h1>

    <p>Hello, <b><%= user.getUsername() %></b></p>

    <a href="booking.html">Book Movie Tickets</a>

    <a href="ViewBookingsServlet">View All Bookings</a>
    
    <a href="LogoutServlet">Logout</a>

</div>

</body>
</html>
