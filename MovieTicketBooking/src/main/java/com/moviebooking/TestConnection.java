
package com.moviebooking;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {

            System.out.println("JDBC Connection Successful!");

            try {
                con.close();
                System.out.println("Connection Closed!");

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            System.out.println("Database Connection Failed!");

        }
    }
}
