
package com.moviebooking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        Connection connection = null;

        try {

            String url = "jdbc:mysql://localhost:3306/MovieTicketDB";
            String username = "root";
            String password = "cdacacts";

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();

        }

        return connection;
    }
}
