package com.jspyiders.jdbc.demo1;

import com.mysql.cj.jdbc.JdbcConnection;

import java.sql.*;

public class ExceptionHandlingDemo {

    public  static Connection getDbConnection()
    {
        Connection con=null;

        String dbUrl="jdbc:mysql://localhost:3306/appusers";
        String user="root";
        String password="Root@123";

        try
        {
            con= DriverManager.getConnection(dbUrl,user,password);
            System.out.println("Connected to database successfully");
        }
        catch (Exception e){
            System.err.println("ERROR while connecting to Database : "+e.getMessage());



        }



        return con;

    }

    public static void addUser()
    {
        String insertSql="insert into appusers.users values"+"(0,'DeleteUser','7654543213','pass123');";

        try
        {
            Connection con=getDbConnection();
            Statement stm=con.createStatement();
            int rowsAffected=stm.executeUpdate(insertSql);
            System.out.println(rowsAffected);
        }

        catch (SQLSyntaxErrorException ex){
            throw new RuntimeException(ex.getMessage());
        }

        catch (SQLException e) {
            throw new DuplicatePhonenumberException("User with mobile number already exists");
        }
    }

    public static void main(String[] args) {
        System.out.println("Program statrs ");
        addUser();

        System.out.println("Program endf ");

    }
}
