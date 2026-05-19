//JDBC connection
package com.Java.JDBC;
import java.sql.*;
public class ExampleJdbc{
    public static void main(String args[]) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            Statement stmt=connection.createStatement();
            int st=stmt.executeUpdate("insert into Laptop values('dell')");
            stmt.close();
            connection.close();
            System.out.println("Table created");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
