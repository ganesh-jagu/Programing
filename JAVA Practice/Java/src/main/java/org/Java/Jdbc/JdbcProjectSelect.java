package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcProjectSelect {
    public static void main(String args[])
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            Statement stmt= con.createStatement();
            ResultSet qu=stmt.executeQuery("SELECT * FROM Railway WHERE Train_ID=2006");
            while(qu.next())
            {
//                int train_Id= qu.getInt("Train_ID");
//                String train_Name=qu.getString("Train_Name");
                System.out.println(qu.getString(1)+":"+ qu.getString(2));
            }
            qu.close();
            stmt.close();
            con.close();
        }
        catch (Exception e)
        {
          e.printStackTrace();
        }
    }
}
