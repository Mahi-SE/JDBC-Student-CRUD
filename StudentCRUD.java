package com.project.jdbc.utility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;


public class StudentCRUD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Connection con = DbConnection.getMysqlDbConnection();

        try {

            // Step 1: Create Table
            Statement st = con.createStatement();
            String createTable = "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "city VARCHAR(50))";

            st.executeUpdate(createTable);
            System.out.println("Student table ready");

            int choice;

            do {
                System.out.println("\n1.Insert\n2.Update\n3.Delete\n4.Exit");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Enter ID:");
                        int id = sc.nextInt();

                        System.out.println("Enter Name:");
                        String name = sc.next();

                        System.out.println("Enter City:");
                        String city = sc.next();

                        PreparedStatement ps1 = con.prepareStatement(
                                "INSERT INTO student VALUES(?,?,?)"
                        );
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setString(3, city);

                        ps1.executeUpdate();
                        System.out.println("Record Inserted");
                        break;

                    case 2:
                        System.out.println("Enter ID to update:");
                        int uid = sc.nextInt();

                        System.out.println("Enter new City:");
                        String newCity = sc.next();

                        PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE student SET city=? WHERE id=?"
                        );
                        ps2.setString(1, newCity);
                        ps2.setInt(2, uid);

                        ps2.executeUpdate();
                        System.out.println("Record Updated");
                        break;

                    case 3:
                        System.out.println("Enter ID to delete:");
                        int did = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                                "DELETE FROM student WHERE id=?"
                        );
                        ps3.setInt(1, did);

                        ps3.executeUpdate();
                        System.out.println("Record Deleted");
                        break;

                    case 4:
                        System.out.println("Exited...");
                        break;
                }

            } while (choice != 4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
