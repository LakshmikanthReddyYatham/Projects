package com.jspyiders.jdbc.demo1;

import java.sql.*;
import java.util.Scanner;

public class Demo2 {
     static final String dburl="jdbc:mysql://localhost:3306/appusers";
     static final String user="root";
     static final String password="Root@123";
     static final Scanner scn=new Scanner(System.in);

     public static void getUsers(){
         String selectSQL="select * from appusers.users";

         try
         {
             Connection con= DriverManager.getConnection(dburl,user,password);
             Statement stm= con.createStatement();
             ResultSet rs=stm.executeQuery(selectSQL);



             while(rs.next()==true) {

                 int userid = rs.getInt("userid");
                 String name = rs.getString("name");
                 String mobile = rs.getString("mobile");
                 String password = rs.getString("password");

                 System.out.println(userid+" "+name+" "+mobile+" "+password);

             }



         }
         catch(Exception e)
         {
             System.out.println(e);
         }
     }
     public static  void getUserMobile(){
         String selectSQL="select * from appusers.users where mobile=?";

         try {
             Connection con = DriverManager.getConnection(dburl, user, password);
             PreparedStatement ps = con.prepareStatement(selectSQL);
             System.out.println("enter user mobile number to search");
             String mobile = scn.next();
             ps.setString(1, mobile);
             ResultSet rs = ps.executeQuery();

             if (rs.next() == true) {
                 String name = rs.getString("name");
             } else {
                 System.out.println("user not found");
             }
         }
         catch(Exception e)
         {
             System.out.println(e);
         }

     }
    public static void main(String[] args) {
        System.out.println("program starts");

        getUsers();
        getUserMobile();


        System.out.println("program ends");

    }
}
