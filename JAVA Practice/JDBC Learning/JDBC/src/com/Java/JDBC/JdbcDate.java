package com.Java.JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcDate {
    public static void main(String[] args) {
//        Date dt1= new Date();
//        System.out.println(dt1);
//        long dt2= dt1. getTime();
//        System.out.println(dt2);
//        java.sql.Date dt3= new java.sql.Date(dt2);
//        System.out.println(dt3);

       try {
//           Scanner sc = new Scanner(System.in);
//           String query= "INSERT INTO Railway VALUES(?,?,?)";
           // Database connection
           Class.forName("com.mysql.cj.jdbc.Driver");
           Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
           Statement st= con.createStatement();
           st.executeUpdate("ALTER TABLE Railway DROP COLUMN Train_Date");
//           PreparedStatement pst= con.prepareStatement(query);
           //User Data
//           System.out.println("Enter the Train ID");
//           int id= sc.nextInt();
//           System.out.println("Enter the train name");
//           String name= sc.next();
//           // Date
//           System.out.println("Enter train Arraivel Time : (DD-MM-YYYY) ");
//           String dt1 = sc.next();
//           SimpleDateFormat sdt = new SimpleDateFormat("dd-MM-yyyyy");
//           java.util.Date dt2 = sdt.parse(dt1);
//           System.out.println(dt2);
//           long dt3 = dt2.getTime();
//           java.sql.Date dt4 = new java.sql.Date(dt3);
//           System.out.println(dt4);
//           pst.setInt(1,id);
//           pst.setString(2,name);
//           pst.setDate(3,dt4);
//           //Execution
//           pst.executeUpdate();
//           pst.close();
//           con.close();
           st.close();
           con.close();
       }
       catch (Exception e)
       {
           e.printStackTrace();
       }
    }
}
