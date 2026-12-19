
package com.moviebooking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import com.moviebooking.DBConnection;
import com.moviebooking.model.Booking;

public class BookingDAO {

    public boolean addBooking(Booking booking) {

        String priceQuery =
            "SELECT ticket_price FROM movies WHERE movie_id = ?";

        String insertQuery =
            "INSERT INTO bookings " +
            "(user_id, customer_name, mobile_number, movie_id, " +
            "show_date, show_time, number_of_tickets, " +
            "seat_category, total_amount) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            double ticketPrice = 0;

            // Get movie ticket price
            try (PreparedStatement ps =
                     con.prepareStatement(priceQuery)) {

                ps.setInt(1, booking.getMovieId());

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        ticketPrice = rs.getDouble("ticket_price");
                    } else {
                        System.out.println("Movie not found!");
                        return false;
                    }
                }
            }

            // Calculate seat category price
            double multiplier = 1.0;

            if (booking.getSeatCategory().equalsIgnoreCase("Gold")) {
                multiplier = 1.25;
            } else if (booking.getSeatCategory().equalsIgnoreCase("Platinum")) {
                multiplier = 1.50;
            }

            double totalAmount =
                ticketPrice * multiplier * booking.getNumberOfTickets();

            booking.setTotalAmount(totalAmount);

            // Insert booking into database
            try (PreparedStatement ps =
                     con.prepareStatement(insertQuery,
                         Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, booking.getUserId());
                ps.setString(2, booking.getCustomerName());
                ps.setString(3, booking.getMobileNumber());
                ps.setInt(4, booking.getMovieId());
                ps.setDate(5,
                    java.sql.Date.valueOf(booking.getShowDate()));
                ps.setString(6, booking.getShowTime());
                ps.setInt(7, booking.getNumberOfTickets());
                ps.setString(8, booking.getSeatCategory());
                ps.setDouble(9, totalAmount);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            booking.setBookingId(keys.getInt(1));
                        }
                    }

                    System.out.println("Booking Saved Successfully!");
                    System.out.println("Total Amount: " + totalAmount);

                    return true;
                }
            }

        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
        }

        return false;
    }


public java.util.List<Booking> getAllBookings() {

    java.util.List<Booking> bookingList = new java.util.ArrayList<>();

    String sql = "SELECT * FROM bookings ORDER BY booking_id ASC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Booking booking = new Booking();

            booking.setBookingId(rs.getInt("booking_id"));
            booking.setUserId(rs.getInt("user_id"));
            booking.setCustomerName(rs.getString("customer_name"));
            booking.setMobileNumber(rs.getString("mobile_number"));
            booking.setMovieId(rs.getInt("movie_id"));
            booking.setShowDate(rs.getDate("show_date").toString());
            booking.setShowTime(rs.getString("show_time"));
            booking.setNumberOfTickets(rs.getInt("number_of_tickets"));
            booking.setSeatCategory(rs.getString("seat_category"));
            booking.setTotalAmount(rs.getDouble("total_amount"));
            bookingList.add(booking);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return bookingList;
}
}
