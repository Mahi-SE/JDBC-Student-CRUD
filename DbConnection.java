package com.project.jdbc.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    private static Connection con = null;

    public static Connection getMysqlDbConnection() {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Mahima",
                    "root",
                    "1968"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println("Database Connection Failed");
            e.printStackTrace();
        }

        return con;
    }
}