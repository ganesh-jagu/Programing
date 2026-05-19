package org.Java.Jdbc;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class JdbcImg {
    public static void main(String[] args) {
        try{
//            String que= "CREATE TABLE Img_Vid(Name VARCHAR(30), Img_Vid BLOB)";
            String query="INSERT INTO Img_Vid VALUES(?,?)";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            PreparedStatement pst= con.prepareStatement(query);
            File file= new File("C:\\Ganesh Personal\\Ganesh Personal\\Ekadantaya Vakratundaya.mp3");
            FileInputStream fin= new FileInputStream(file);
            System.out.println(fin);
            int len= (int) file.length();
            pst.setString(1,"Audio");
            pst.setBinaryStream(2,fin,len);
            pst.executeUpdate();
            System.out.println("Image inserted in DataBase");
            pst.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
