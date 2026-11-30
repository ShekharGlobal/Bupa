package com.bupa.jdbc;

import java.sql.*;
import java.util.Scanner;

/**
 * CREATE DEFINER=`root`@`localhost` PROCEDURE `getEmployee`(
    IN empId INT,
    OUT firstName VARCHAR(50),
    OUT lastName VARCHAR(50)
)
BEGIN
    SELECT fname, lname
    INTO firstName, lastName
    FROM emp
    WHERE id = empId;
END
 */
public class CallableStatementEx2 {

    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bupadb","root", "root");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        CallableStatement cs =con.prepareCall("{call getEmployee(?,?,?)}");

        // IN parameter
        cs.setInt(1, id);

        // OUT parameters
        cs.registerOutParameter(2, Types.VARCHAR);
        cs.registerOutParameter(3, Types.VARCHAR);

        // Execute stored procedure
        cs.execute();

        // Retrieve output
        System.out.println("First Name: " + cs.getString(2));
        System.out.println("Last Name: " + cs.getString(3));

        cs.close();
        con.close();
        sc.close();
    }
}