package com.HibernateDemo4;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {
	public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department("IT Department");

        Employee e1 = new Employee("Amit", dept);
        Employee e2 = new Employee("Rohit", dept);
        Employee e3 = new Employee("Neha", dept);

        dept.setEmployees(Arrays.asList(e1, e2, e3));

        session.save(dept);

        tx.commit();
        session.close();

        System.out.println("One-To-Many Data Inserted Successfully!");
    }
}