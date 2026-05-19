//package org.Hiberanate;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class Main {
//    public static void main(String[] args) {
//
//            Student stu= new Student();
////            stu.setStu_Id(1);
//            stu.setStu_Name("Nani");
//            stu.setStu_Mail("nani@gmail.com");
//            stu.setStu_marks(90);
//
//
//        // Step 1: Load Hibernate configuration
//        Configuration con= new Configuration().configure("hibernate.cfg.xml");
////         con.addAnnotatedClasses(Student.class);
//
//       // Step 2: Create SessionFactory
//        SessionFactory factory= con.buildSessionFactory();
//        // Step 3: Open session
//        Session session= factory.openSession();
//        // Step 4: Begin transaction
//        Transaction tx= session.beginTransaction();
//        // Step 5: Create and set Student object-- it is alredy do in starting creation of object and pass the data
//
//        // Step 6: Save the object
//        session.persist(stu);
//        // Step 7: Commit transaction
//        tx.commit();
//        // Step 8: Close session and factory
//        session.close();
//        factory.close();
//        System.out.println("Student saved successfully");
//
//    }
//}