
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.moviebooking.model.Booking" %>

<%
    List<Booking> bookings =
        (List<Booking>) request.getAttribute("bookings");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Movie Bookings</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #e8f0f8;
        padding: 25px;
    }

    h1 {
        text-align: center;
        color: #333;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background-color: white;
    }

    th, td {
        border: 1px solid #ccc;
        padding: 12px;
        text-align: center;
    }

    th {
        background-color: #007bff;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    a {
        display: inline-block;
        margin: 20px 0;
        padding: 10px 20px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
</style>

</head>

<body>

<h1>All Movie Bookings</h1>

<table>

    <tr>
        <th>Booking ID</th>
        <th>Customer Name</th>
        <th>Mobile</th>
        <th>Movie ID</th>
        <th>Show Date</th>
        <th>Show Time</th>
        <th>Tickets</th>
        <th>Seat Category</th>
        <th>Total Amount</th>
    </tr>

    <%
        if (bookings != null && !bookings.isEmpty()) {
            for (Booking booking : bookings) {
    %>

    <tr>
        <td><%= booking.getBookingId() %></td>
        <td><%= booking.getCustomerName() %></td>
        <td><%= booking.getMobileNumber() %></td>
        <td><%= booking.getMovieId() %></td>
        <td><%= booking.getShowDate() %></td>
        <td><%= booking.getShowTime() %></td>
        <td><%= booking.getNumberOfTickets() %></td>
        <td><%= booking.getSeatCategory() %></td>
        <td>₹<%= booking.getTotalAmount() %></td>
    </tr>

    <%
            }
        } else {
    %>

    <tr>
        <td colspan="9">No bookings found!</td>
    </tr>

    <%
        }
    %>

</table>

<a href="booking.html">Book Another Ticket</a>

</body>
</html>
