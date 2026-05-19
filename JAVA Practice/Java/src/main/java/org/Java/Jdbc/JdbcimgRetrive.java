package org.Java.Jdbc;

import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class JdbcimgRetrive {
    public static void main(String[] args) {
        try{
            String query="SELECT Img_Vid FROM img_vid WHERE Name=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            PreparedStatement pst= con.prepareStatement(query);
            pst.setString(1,"Ganesh Profile");
            //Retriving
            ResultSet rs= pst.executeQuery();
            FileOutputStream fop= new FileOutputStream("C:\\Ganesh Personal\\Ganesh Personal\\Retrivedphoto.jpg");
            if(rs.next())
            {
                fop.write(rs.getBytes(1));
                System.out.println("File retrieved");
            }
            else
            {
                System.out.println("Error");
            }
//            if(rs.next())
//            {
//                InputStream inp= rs.getBinaryStream("Img_Vid");
//                try (OutputStream out= new FileOutputStream("C:\\Ganesh Personal\\Ganesh Personal\\RetrivedProfile.jpg")) {
//
//                    byte[] buffer = new byte[1024];
//                    int bytesRead;
//                    while ((bytesRead = inp.read(buffer)) != -1)
//                    {
//                        out.write(buffer, 0, bytesRead);
//                    }
//                }
//                System.out.println("Video Retrived and seved on: C:\\Ganesh Personal\\Ganesh Personal\\Reterived image.jpg");
//            }
//            else {
//                System.out.println("No record");
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
