//package org.Hiberanate;
//import java.util.Scanner;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class InsertingMultipleData {
//    public static void main(String[] args) {
//        try{
//            Configuration con= new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class);
//            SessionFactory factory= con.buildSessionFactory();
//            Session session= factory.openSession();
//            Transaction tr= session.beginTransaction();
//
//            Scanner sc= new Scanner(System.in);
//            while (true)
//            {
//                Student stu= new Student();
//                System.out.println("Enter the student Name:");
//                String name=sc.next();
//                stu.setName(name);
//                System.out.println("Enter the Student Mail");
//                String mail= sc.next();
//                stu.setStu_Mail(mail);
//                System.out.println("Enter the Student marks");
//                int marks=sc.nextInt();
//                stu.setStu_marks(marks);
//
//                session.persist(stu);
//
//                System.out.println("If you want to insert another student(Y,N)");
//                String opt=sc.next();
//                if(opt.equalsIgnoreCase("N")){
//                    break;
//                }
//            }
//            tr.commit();
//            session.close();
//            factory.close();
//            System.out.println("Student saved successfully");
//        }
//        catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//
//    }
//}
