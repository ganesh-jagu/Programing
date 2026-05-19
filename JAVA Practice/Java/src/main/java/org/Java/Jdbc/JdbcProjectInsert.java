package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class JdbcProjectInsert {
    public static void main(String args[])
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("Jdbc:mysql://localhost:3306/jdbc","root","root");
            Statement stmt=con.createStatement();
            int query=stmt.executeUpdate("INSERT INTO Railway VALUES (2078, 'Godavari'),(2079, 'Rathnachal'),(1097,'JanmaBhoomi')");
            stmt.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
