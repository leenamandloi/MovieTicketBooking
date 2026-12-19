
package com.moviebooking.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.moviebooking.dao.BookingDAO;
import com.moviebooking.model.Booking;
import com.moviebooking.model.User;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        try {
            User user = (User) session.getAttribute("user");

            String customerName = request.getParameter("customerName");
            String mobileNumber = request.getParameter("mobileNumber");
            int movieId = Integer.parseInt(request.getParameter("movieId"));
            String showDate = request.getParameter("showDate");
            String showTime = request.getParameter("showTime");

            int numberOfTickets = Integer.parseInt(
                request.getParameter("numberOfTickets"));

            String seatCategory = request.getParameter("seatCategory");

            if (customerName == null || customerName.trim().isEmpty()
                    || mobileNumber == null
                    || !mobileNumber.matches("[0-9]{10}")
                    || numberOfTickets < 1 || numberOfTickets > 10
                    || showDate == null || showDate.isEmpty()
                    || showTime == null || showTime.isEmpty()
                    || seatCategory == null
                    || !(seatCategory.equals("Silver")
                         || seatCategory.equals("Gold")
                         || seatCategory.equals("Platinum"))) {

                response.getWriter().println("<h2>Invalid booking details!</h2>");
                response.getWriter().println(
                    "<a href='booking.html'>Try Again</a>");
                return;
            }

            Booking booking = new Booking();

            booking.setUserId(user.getUserId());
            booking.setCustomerName(customerName);
            booking.setMobileNumber(mobileNumber);
            booking.setMovieId(movieId);
            booking.setShowDate(showDate);
            booking.setShowTime(showTime);
            booking.setNumberOfTickets(numberOfTickets);
            booking.setSeatCategory(seatCategory);

            BookingDAO dao = new BookingDAO();

            if (dao.addBooking(booking)) {

                request.setAttribute("booking", booking);

                request.getRequestDispatcher("confirmation.jsp")
                       .forward(request, response);

            } else {
                PrintWriter out = response.getWriter();
                out.println("<h2>Booking Failed!</h2>");
                out.println("<a href='booking.html'>Try Again</a>");
            }

        } catch (NumberFormatException e) {
            response.getWriter().println("<h2>Invalid numeric value!</h2>");
        } catch (IllegalArgumentException e) {
            response.getWriter().println("<h2>Invalid booking date!</h2>");
        }
    }
}
