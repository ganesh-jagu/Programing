package org.Java.Jdbc;

import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class JdbcText {
    public static void main(String[] args) {
        try{
//            String query="CREATE TABLE text_pdf(Name varchar(40),Text_pdf LONGTEXT)";
            String que= "INSERT INTO text_pdf VALUES(?,?)";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
            PreparedStatement pst = con.prepareStatement(que);
            File file= new File("C:\\Ganesh Personal\\Vijay resume main.docx");
            int len= (int) file.length();
            FileReader fir= new FileReader(file);
            pst.setString(1,"Word");
            pst.setCharacterStream(2,fir,len);
            pst.executeUpdate();
            pst.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
