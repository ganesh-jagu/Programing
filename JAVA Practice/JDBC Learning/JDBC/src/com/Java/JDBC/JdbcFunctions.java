package com.Java.JDBC;
import java.sql.*;
public class JdbcFunctions {
    public static void main(String[] args) {
        // using PrintedStatemnt
//        try {
//            String query=" Select TotalTrains()";
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
//            PreparedStatement pst = con.prepareStatement(query);
//            ResultSet rs= pst.executeQuery();
//            if(rs.next()){
//                int totalTrains= rs.getInt(1);
//                System.out.println("Total Trains are: "+totalTrains);
//            }
//            rs.close();
//            pst.close();
//            con.close();
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }

        // Using CallableStatement
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root", "root");
            CallableStatement cst= con.prepareCall("{?=CALL TotalTrains()}");
            Statement st= con.createStatement();
            st.executeUpdate("INSERT INTO Railway VALUES(2089, 'Simhadri')");
            cst.registerOutParameter(1,Types.INTEGER);
            cst.execute();
            int train=cst.getInt(1);
            System.out.println("Total Trains :"+train);
            cst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
