package com.bupa.dao;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Get Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter First Name: ");
                    String fname = sc.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lname = sc.nextLine();

                    employeeService.addEmployee(
                        new Employee(id, fname, lname)
                    );

                    break;
                }

                case 2: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    Employee employee = employeeService.getEmployee(id);

                    if (employee != null) {
                        System.out.println(employee);
                    } else {
                        System.out.println("Employee not found");
                    }

                    break;
                }

                case 3: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Employee employee = employeeService.getEmployee(id);

                    if (employee != null) {

                        System.out.print("Enter New First Name: ");
                        String fname = sc.nextLine();

                        System.out.print("Enter New Last Name: ");
                        String lname = sc.nextLine();

                        employee.setFname(fname);
                        employee.setLname(lname);

                        employeeService.updateEmployee(employee);

                        System.out.println(employeeService.getEmployee(id));

                    } else {
                        System.out.println("Employee not found");
                    }

                    break;
                }

                case 4: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    employeeService.deleteEmployee(id);

                    break;
                }

                case 5: {
                    employeeService.printAllEmployees();

                    break;
                }

                case 6: {
                    System.out.println("Application closed");

                    break;
                }

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}