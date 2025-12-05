package com.jspyiders.jdbc.demo1;

import java.sql.*;

public class SQLInjectionDemo {
    private static final String dburl = "jdbc:mysql://localhost:3306/appusers";
    private static final String user = "root";
    private static final String pass = "Root@123";

    public static void loginv2(String mobile, String password) {
        String selectSql = "select * from users where mobile=? and password=?";

        try {
            Connection con = DriverManager.getConnection(dburl, user, pass);

            PreparedStatement psm = con.prepareStatement(selectSql);
            psm.setString(1, mobile);
            psm.setString(2, password);
            System.out.println("query:" + psm);

            ResultSet rs = psm.executeQuery();
            if (rs.next()) {
                System.out.println("login success");
            } else {
                System.out.println("login failed");
            }
        } catch (SQLException e) {
            throw  new RuntimeException(e);
        }
    }

    public static void login(String mobile, String password) {
        String selectSql = "select * from users" + "where mobile='" + mobile + " and password='" + password + "'";

        try {
            Connection con = DriverManager.getConnection(dburl, user, password);
            Statement stm = con.createStatement();

            System.out.println("query:" + selectSql);
            ResultSet rs = stm.executeQuery(selectSql);
            if (rs.next()) {
                System.out.println("login success");
            }
        } catch (SQLException e) {
            throw  new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        System.out.println("program starts..");

        String mobile= "' OR '1'='1'";
        String password= "' OR '1'='1'";
        loginv2(mobile, password);



        System.out.println("program ends..");
    }
}
