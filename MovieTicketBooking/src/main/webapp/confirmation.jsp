
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.moviebooking.model.Booking" %>

<%
    Booking booking = (Booking) request.getAttribute("booking");

    if (booking == null) {
        response.sendRedirect("booking.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking Confirmation</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #e8f0f8;
        text-align: center;
        padding: 30px;
    }

    .container {
        background-color: white;
        width: 450px;
        margin: auto;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 0 10px gray;
    }

    h1 {
        color: green;
    }

    p {
        font-size: 17px;
        text-align: left;
        margin: 12px 0;
    }

    .amount {
        color: green;
        font-size: 22px;
        font-weight: bold;
    }

    a {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 20px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
</style>
</head>

<body>

<div class="container">

    <h1>Booking Successful!</h1>

    <h3>Your movie ticket has been booked.</h3>

    <p><b>Booking ID:</b> <%= booking.getBookingId() %></p>

    <p><b>Customer Name:</b> <%= booking.getCustomerName() %></p>

    <p><b>Mobile Number:</b> <%= booking.getMobileNumber() %></p>

    <p><b>Movie ID:</b> <%= booking.getMovieId() %></p>

    <p><b>Show Date:</b> <%= booking.getShowDate() %></p>

    <p><b>Show Time:</b> <%= booking.getShowTime() %></p>

    <p><b>Number of Tickets:</b> <%= booking.getNumberOfTickets() %></p>

    <p><b>Seat Category:</b> <%= booking.getSeatCategory() %></p>

    <p class="amount">
        Total Amount: ₹<%= booking.getTotalAmount() %>
    </p>

    <a href="booking.html">Book Another Ticket</a>

</div>

</body>
</html>
