package com.jspyiders.jdbc.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Demo {

    public static  void adduser(){
        String name="virat";
        String mobile="1234567890";
        String password="pass123";

        String insertSQL="insert into appusers.users values(0,"+"'"+name+"','"+mobile+"','"+password+"')";

        System.out.println(insertSQL);

    }
    public static void addUserV2()
    {

        int userid=0;
        String name = "Annai";
        String mobile = "987456123 ";
        String password = "pass123";

        String insertsql = "insert into appusers.users values (?,?,?,?) ";
        try {


            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/appusers", "root", "Root@123");
            PreparedStatement ps = con.prepareStatement (insertsql);
            ps.setInt(1,0);
            ps.setString(2, name);
            ps.setString(3, mobile);
            ps.setString(4, password);

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static  void updateUserMobile() {
        String newMobile ="1234567890";
        String currMobile = "7654321098";


        String updateSQL = "update appusers.users set mobile=? where mobile=?";

        try {

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/appusers", "root", "Root@123");
            PreparedStatement ps = con.prepareStatement(updateSQL);
            ps.setString(1,newMobile);
            ps.setString(2,currMobile);


            ps.executeUpdate();


        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println(updateSQL);
    }
    public static  void deleteUserid() {



        String deleteSQL = "Delete from appusers.users where userid=3";

        try {

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/appusers", "root", "Root@123");
            PreparedStatement ps = con.prepareStatement(deleteSQL);



            ps.executeUpdate();


        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println(deleteSQL);
    }
        public static void main(String[] args) {
        System.out.println("program starts...");

        adduser();
        addUserV2();

        updateUserMobile();


        System.out.println("program ends ");
    }
}
