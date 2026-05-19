//package org.Hiberanate;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.query.Query;
//
//import java.util.List;
//
//public class HibernateFetch {
//    public static void main(String[] args) {
//
//        try {
//            Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//            SessionFactory factory = cfg.buildSessionFactory();
//            Session session = factory.openSession();
//            Transaction tran = session.beginTransaction();
////            Student stu = session.get(Student.class, 1);
////        System.out.println(stu.getStu_Id());
////        System.out.println(stu.getStu_Name());
////        System.out.println(stu.getStu_Mail());
////        System.out.println(stu.getStu_marks());
////            System.out.println(stu.getStu_Name());
//            // HQL query (object-oriented, not SQL)
//            Student stu= new Student();
//            Query<Student> query=session.createQuery("from Student", Student.class);
//            // Execute query
//            List<Student> li=query.list();
//            // Print results
//            for(Student s:li)
//            {
//                System.out.println(s.getStu_Id()+"|"+s.getStu_Name()+"|"+s.getStu_Mail()+"|"+s.getStu_marks());
//            }
//            tran.commit();
//            session.close();
//        }
//        catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//}
