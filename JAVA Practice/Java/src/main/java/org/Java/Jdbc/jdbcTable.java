package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbcTable {
    public static void main(String[] args) {
        try{
            String que= "INSERT INTO Bus VALUES(?,?)";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
          PreparedStatement pst = con.prepareStatement(que);
          for (int i=0;i<=5;i++)
          {
              pst.setInt(1,70+i);
              pst.setString(2,"Bus:"+i);
             pst.addBatch();
          }
           int [] rowsins= pst.executeBatch();
          System.out.println(rowsins.length);
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
