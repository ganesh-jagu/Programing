package com.Java.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JdbcDelete {
    public static  void main(String args[])
    {
        try{
            int ID=2008;
            String query="DELETE FROM Railway WHERE Train_ID=?";  //Chennay Express Deleting
            //Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
            PreparedStatement stmt= con.prepareStatement(query);
            stmt.setInt(1,ID);
            int que= stmt.executeUpdate();
            System.out.println(que+"row deleted");
            stmt.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
