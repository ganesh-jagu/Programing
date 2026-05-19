package org.Java.Jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;
public class JdbcCallablestmt {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            CallableStatement clst= con.prepareCall("{call Train(?,?)}");
            Scanner sc=new Scanner(System.in);
            while(true)
            {
                System.out.println("Enter the Train ID");
                int id= sc.nextInt();
                System.out.println("Enter the Train name");
                String name= sc.next();
                clst.setInt(1,id);
                clst.setString(2,name);
                clst.executeQuery();
                System.out.println("IF you enter the any Train details if [Yes/No]");
                String pro= sc.next();
                if(pro.equalsIgnoreCase("No"))
                {
                    break;
                }
            }
            clst.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
