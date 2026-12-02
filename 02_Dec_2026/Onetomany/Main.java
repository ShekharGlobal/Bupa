package com.example.uni.onetomany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // Creating a department
        Department department = new Department();
        department.setName("IT");

        // Adding employees to the department
        Employee emp1 = new Employee();
        emp1.setFirstName("Vijay");
        emp1.setLastName("Kumar");

        Employee emp2 = new Employee();
        emp2.setFirstName("Ajay");
        emp2.setLastName("Kumar");

        department.addEmployee(emp1);
        department.addEmployee(emp2);
        


        // Saving the department (employees will be saved automatically due to CascadeType.ALL)
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(department);
            transaction.commit();
        }

        // Retrieving the department and its employees
        try (Session session = sessionFactory.openSession()) {
            Department retrievedDepartment = session.get(Department.class, 1);

            System.out.println("Department: " + retrievedDepartment.getName());
            for (Employee employee : retrievedDepartment.getEmployees()) {
                System.out.println("Employee: " + employee.getFirstName() + " " + employee.getLastName());
            }
        }

        sessionFactory.close();
    }
}
