package com.jspyiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class delete {
    public static void main(String[] args) {
        String dburl="jdbc:mysql://localhost:3306/appusers";
        String user="root";
        String password="Root@123";

        String deleteSQL="Delete from appusers.users where mobile = '9876543202';";

        System.out.println("data inserted successfully");
        try {
            Connection con = DriverManager.getConnection(dburl, user, password);

            System.out.println("connection successfull");

            Statement stmt = con.createStatement();

            int rowsAffected = stmt.executeUpdate(deleteSQL);
            System.out.println("rows Added");
        }
        catch(SQLException e) {

            e.printStackTrace();
            System.out.println("Enable to Connect to database");
        }
        System.out.println("program ends ");
    }
}
