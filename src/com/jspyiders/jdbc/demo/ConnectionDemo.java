package com.jspyiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    public static void main(String[] args) {
        System.out.println("program starts ");

        String dburl="jdbc:mysql://localhost:3306/db2";
        String user="root";
        String password="Root@123";
        try
        {
            Connection connection= DriverManager.getConnection(dburl,user,password);

            System.out.println("database connection sucessfull");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("unable to connect to database");
        }


        System.out.println("program ends ");
    }
}
