package com.HibernateDemo2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class App {
    public static void main(String[] args) {
        
        SessionFactory factory = HibernateUtil.getSessionFactory();

        //insert
        Session session  = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        Student s1 = new Student("ram", 8, "ghaziabad");
        Student s2 = new Student("sp", 9, "delhi");
        Student s3 = new Student("raju", 10, "agra");

        session.save(s1);
        session.save(s2);
        session.save(s3);

        transaction.commit();
        session.close();

        //read
        session = factory.openSession();
        Query<Student> selectQuery = session.createQuery("from Student", Student.class);
        List<Student> students = selectQuery.list();
        
        System.out.println("---- All Students ----");
        for(Student s : students) {
            System.out.println(s.getId() + " " + s.getName() + " " + s.getCity());
        }
        session.close();

        //update
        session  = factory.openSession();
        transaction = session.beginTransaction();
        
        Query<?> updateQuery = session.createQuery("update Student set city = :city where id = :id");
        updateQuery.setParameter("city", "pune");
        updateQuery.setParameter("id", 10);
        updateQuery.executeUpdate();
        
        transaction.commit();
        session.close();

        //delete
        session = factory.openSession();
        transaction = session.beginTransaction();
        
        Query<?> deleteQuery = session.createQuery("delete from Student where id = :id");
        deleteQuery.setParameter("id", 9);
        deleteQuery.executeUpdate();
        
        transaction.commit();
        session.close();

        factory.close();
        System.out.println("---- Done ----");
    }
}
