package com.Java.JDBC;
import  java.sql.*;

public class JdbcProject1 {
    public static void main(String args[])
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
            Statement st= con.createStatement();
            int rs= st.executeUpdate("CREATE TABLE Railway(Train_ID INT, Train_Name VARCHAR(30))");
            st.close();
            con.close();
            System.out.println("Table created");
        }
        catch (Exception e)
        {
           e.printStackTrace();
        }

    }
}
