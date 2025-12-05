package com.jspyiders.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TranscationsDemo {
    private  static final String dburl="jdbc:mysql://localhost:3306/appusers";
     private static final String user="root";
   private static final String password="Root@123";


    public static void main(String[] args) {

        System.out.println("program stats ..");

        try
        {
            Connection con=DriverManager.getConnection(dburl,user,password);
            con.setAutoCommit(false);
            System.out.println("adding user");
            String insertSQL="insert into appusers.users values" +
                    "(0,'Giri','9876543200','giri123');";
            Statement stm= con.createStatement();
            stm.execute(insertSQL);
            System.out.println("adding user successfully");

            System.out.println("update user" );

            String updateSQL="update appusers.users set mobile = '1234567890' where userid = 2;";
            Statement stm1= con.createStatement();
            int rowsAffected=stm1.executeUpdate(updateSQL);
//            if(rowsAffected==1)
//            {
//                throw new SQLException("user with mobile not found");
//            }
//            System.out.println("update user successfully:"+rowsAffected+" rows affected");
            con.commit();

        }
        catch (SQLException e){
            e.printStackTrace();

            try
            {

            } catch (Exception e1)  {
                e1.printStackTrace();

            }
        }




        System.out.println("program ends ..");
    }
}
