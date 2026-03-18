package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        // Step 1: Load Hibernate configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Step 2: Create SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();

        // Step 3: Open Session
        Session session = factory.openSession();

        // Step 4: Begin Transaction
        Transaction tx = session.beginTransaction();

        // Step 5: Create Student object
        Student s = new Student(2, "ganesh", "ghaziabad");

        // Step 6: Save object
        session.save(s);

        // Step 7: Commit transaction
        tx.commit();

        // Step 8: Close resources
        session.close();
        factory.close();

        System.out.println("Student record inserted successfully!");
    }
}
