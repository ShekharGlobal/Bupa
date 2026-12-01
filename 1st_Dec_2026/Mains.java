package com.example.basic.annotation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.bupa.config.HibernateConfig;

public class Mains {

    public static void main(String[] args) {

        SessionFactory factory = HibernateConfig.getSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Create object using no-argument constructor
        Employee emp = new Employee();

        // Initialize properties using setters
        emp.setId(109);
        emp.setFirstName("vijay");
        emp.setLastName("S");

        // Persist employee object
        session.persist(emp);

        // Commit transaction
        tx.commit();

        session.close();
        factory.close();

        System.out.println("Employee inserted successfully");
    }
}