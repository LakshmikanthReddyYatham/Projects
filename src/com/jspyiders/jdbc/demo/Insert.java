package com.jspyiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert {
    public static void main(String[] args) throws SQLException {
        System.out.println("program starts ");

        String dburl="jdbc:mysql://localhost:3306/appusers";
        String user="root";
        String password="Root@123";

        String insertSQL="insert into appusers.users values" +
                "(0,'krishna','9876543201','Reddy02');";

        System.out.println("data inserted successfully");
    try {
        Connection con = DriverManager.getConnection(dburl, user, password);

        System.out.println("connection successfull");

        Statement stmt = con.createStatement();

        int rowsAffected = stmt.executeUpdate(insertSQL);
        System.out.println("rows Added");
    }
        catch(SQLException e) {

            e.printStackTrace();
            System.out.println("Enable to Connect to database");
        }
        System.out.println("program ends ");
    }
}
