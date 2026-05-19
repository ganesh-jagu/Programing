package org.Hiberanate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Embedable {
    public static void main(String[] args) {
        try{
            Configuration cfg= new Configuration().configure("hibernate.cfg.xml");
            SessionFactory factory= cfg.buildSessionFactory();
            Session session= factory.openSession();
            Transaction tr= session.beginTransaction();

            StuName sname= new StuName();
            sname.setFname("Jagu");
            sname.setMname("Ganesh");
            sname.setLname("Nani");

            Student stu= new Student();
            stu.setName(sname);
            stu.setStu_Mail("nani@gmail.com");
            stu.setStu_marks(43);

            session.persist(stu);
            tr.commit();
            session.close();
            factory.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
