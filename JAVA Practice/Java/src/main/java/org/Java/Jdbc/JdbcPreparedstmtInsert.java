package org.Java.Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JdbcPreparedstmtInsert {
    public static void main(String[] args) {
        try{
            String query="INSERT INTO Railway VALUES(?,?)";
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            PreparedStatement pst= con.prepareStatement(query);
            Scanner sc= new Scanner(System.in);
            while(true){
                System.out.println("Enter the Train ID:");
                int id= sc.nextInt();
                System.out.println("Enter the Train Name");
                String name= sc.next();
                pst.setInt(1,id);
                pst.setString(2,name);
                pst.executeUpdate();
                System.out.println("Do You Enter the next train Details or not ");
                System.out.println("If you need to Enter type Yes ");
                System.out.println("Dont Enter then Type NO");
                String res= sc.next();
                if(res.equalsIgnoreCase("no")){
                    break;
                }
            }
            pst.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
