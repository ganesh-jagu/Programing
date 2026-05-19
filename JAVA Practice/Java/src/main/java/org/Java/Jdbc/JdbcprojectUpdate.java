package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class JdbcprojectUpdate {
    public static  void main(String args[])
    {
        try{
            int ID=2006;
            String name="Godavari";
            String query="UPDATE Railway SET Train_Name= ? Where Train_ID= ?";
            //Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
            PreparedStatement stmt= con.prepareStatement(query);
            stmt.setInt(2,ID);
            stmt.setString(1,name);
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
