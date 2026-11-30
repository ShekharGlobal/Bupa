package com.bupa.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
/**CREATE TABLE emp (
    id INT PRIMARY KEY,
    fname VARCHAR(50),
    lname VARCHAR(50)
);
**/
public class PreaparedEx {

    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bupadb", "root", "root");

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {

                    // INSERT OPERATION

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter First Name: ");
                    String fname = sc.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lname = sc.nextLine();

                    PreparedStatement insert =
                            con.prepareStatement(
                            "INSERT INTO emp (id, fname, lname) VALUES (?, ?, ?)");

                    insert.setInt(1, id);
                    insert.setString(2, fname);
                    insert.setString(3, lname);

                    int result = insert.executeUpdate();

                    System.out.println(result + " Record Inserted");

                    insert.close();

                    break;
                }

                case 2: {

                    // UPDATE OPERATION

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New First Name: ");
                    String fname = sc.nextLine();

                    PreparedStatement update =
                            con.prepareStatement(
                            "UPDATE emp SET fname = ? WHERE id = ?");

                    update.setString(1, fname);
                    update.setInt(2, id);

                    int resultUpdate = update.executeUpdate();

                    if (resultUpdate > 0) {
                        System.out.println(resultUpdate + " Record Updated");
                    } else {
                        System.out.println("Employee Not Found");
                    }

                    update.close();

                    break;
                }

                case 3: {

                    // DELETE OPERATION

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    PreparedStatement delete =
                            con.prepareStatement(
                            "DELETE FROM emp WHERE id = ?");

                    delete.setInt(1, id);

                    int resultDelete = delete.executeUpdate();

                    if (resultDelete > 0) {
                        System.out.println(resultDelete + " Record Deleted");
                    } else {
                        System.out.println("Employee Not Found");
                    }

                    delete.close();

                    break;
                }

                case 4: {

                    // SELECT OPERATION

                    PreparedStatement select =
                            con.prepareStatement(
                            "SELECT id, fname, lname FROM emp");

                    ResultSet rs = select.executeQuery();

                    while (rs.next()) {

                        System.out.println("Employee's ID : "
                                + rs.getInt(1));

                        System.out.println("Employee's First Name : "
                                + rs.getString(2));

                        System.out.println("Employee's Last Name : "
                                + rs.getString(3));

                        System.out.println("==================");
                    }

                    rs.close();
                    select.close();

                    break;
                }

                case 5: {

                    System.out.println("Thank you! Application Closed.");

                    break;
                }

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
        con.close();
    }
}