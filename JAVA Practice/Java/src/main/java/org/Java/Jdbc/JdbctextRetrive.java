package org.Java.Jdbc;

import java.io.FileWriter;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class JdbctextRetrive {
    public static void main(String[] args) {
        try {
            String que = "SELECT Text_pdf FROM text_pdf Where Name=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");
            PreparedStatement pst = con.prepareStatement(que);
            pst.setString(1,"PDF");
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                Reader r = rs.getCharacterStream(1);
                FileWriter writer = new FileWriter("C:\\Ganesh Personal\\Ganesh Personal\\retrivedpdf.pdf");
                int i;
                while ((i = r.read()) != -1) {
                    writer.write(i);
                }
                System.out.println("File crated");
                writer.close();
            } else {
                System.out.println("File not created");
            }
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}