package com.HibernateDemo3;

import org.hibernate.Session;
import org.hibernate.Transaction;

import javax.validation.ConstraintViolationException;

public class App {

    public static void main(String[] args) {

        System.out.println("Application started");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Student s1 = new Student(
                    98,
                    "satya",
                    "ghaziabad",
                    "wrong1@gmail.com"
            );

            session.save(s1);   // Validation should fail here
            tx.commit();

        } catch (ConstraintViolationException e) {

            System.out.println("Validation Errors:");

            e.getConstraintViolations().forEach(v -> {
                System.out.println(v.getPropertyPath() + " : " + v.getMessage());
            });

            tx.rollback();
        }
        catch (Exception e) {
            e.printStackTrace();
            tx.rollback();
        }

        session.close();
        System.out.println("Application ended");
    }
}
