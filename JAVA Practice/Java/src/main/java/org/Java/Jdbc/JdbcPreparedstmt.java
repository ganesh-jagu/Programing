package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class JdbcPreparedstmt {
    public static  void main(String args[])
    {
        try{
            int ID=2005;
            String name="Passenger";
            String query="INSERT INTO Railway VALUES(?,?)";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
            PreparedStatement stmt= con.prepareStatement(query);
            stmt.setInt(1,ID);
            stmt.setString(2,name);
            int que= stmt.executeUpdate();
            stmt.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
