package com.jspyiders.jdbc.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo1 {
    public static void main(String[] args) {
        System.out.println("program starts ..");

        String dburl="jdbc:mysql://localhost:3306/db2";
        String user="root";
        String password="Root@123";

        String insertSQL="insert into db2.emp values"+
                "(7309,'chanti','manager','7766','1982-01-12',20000,220, 20)";

        try {
            Connection conn= DriverManager.getConnection(dburl,user,password);
            System.out.println("Connected to database successfully");

            Statement stm=conn.createStatement();
            int rowsEffected=stm.executeUpdate(insertSQL);

            System.out.println("rows affected="+rowsEffected);
        }
        catch (SQLException e){
            e.printStackTrace();
            System.out.println("Connection failed");
        }

        System.out.println("program ends ..");
    }
}
