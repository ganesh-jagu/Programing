package org.Java.Hibernat;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Student stu = new Student();
        stu.setName("Ganesh");
        stu.setClas("10th");
        stu.setRoll(43);

        // Load Hibernate configuration
        Configuration con = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class);

        SessionFactory sf = con.buildSessionFactory();
        Session session = sf.openSession();

        try {
            session.beginTransaction();
            session.persist(stu);  // save student
            session.getTransaction().commit();
            System.out.println("Student saved successfully!");
        } finally {
            session.close();
            sf.close();
        }
    }
}
