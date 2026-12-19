
package com.moviebooking.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.moviebooking.dao.UserDAO;
import com.moviebooking.model.User;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        PrintWriter out = response.getWriter();

        if (username == null || username.trim().isEmpty()
                || password == null || password.length() < 5) {

            out.println("<h2>Enter a username and a password of at least 5 characters.</h2>");
            out.println("<a href='register.html'>Try Again</a>");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            out.println("<h2>Registration Successful!</h2>");
            out.println("<a href='login.html'>Login Now</a>");
        } else {
            out.println("<h2>Registration Failed! Username may already exist.</h2>");
            out.println("<a href='register.html'>Try Again</a>");
        }
    }
}
