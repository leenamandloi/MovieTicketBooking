
package com.moviebooking;

import com.moviebooking.dao.UserDAO;
import com.moviebooking.model.User;

public class TestUserDAO {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        // Register User
        User user = new User();

        user.setUsername("leena");
        user.setPassword("12345");

        boolean result = dao.registerUser(user);

        if (result) {
            System.out.println("User Registered Successfully!");
        } else {
            System.out.println("User Registration Failed!");
        }

        // Login User
        User login = dao.loginUser("leena", "12345");

        if (login != null) {
            System.out.println("Login Successful!");
            System.out.println("Welcome " + login.getUsername());
        } else {
            System.out.println("Invalid Username or Password!");
        }
    }
}
