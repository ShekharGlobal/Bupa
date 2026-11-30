
package com.bupa.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * CREATE TABLE Employee (
    sno INT PRIMARY KEY,
    name VARCHAR(100),
    address VARCHAR(200),
    designation VARCHAR(100)
);
 */
public class CRUDOperations {

	public static Connection con = null;

	public static void main(String args[]) {
		CRUDOperations co = new CRUDOperations();
		try {
			con = co.createDBConnection();
			
			/* 1.Insert Employee into the database */
			//co.insertEmployee();

			/* 2.update Employee */
			 //co.updateEmployee();

			
			/* 3.delete Employee */
			co.deleteEmployee();
			
			
			/* 4.select Employees from database */
			   co.selectEmployee();
			
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			try {
				if (con != null && !con.isClosed()) {
					con.close();
				}
			} catch (SQLException se) {
				System.out.println("Error closing connection: " + se.getMessage());
			}
		}
	}

	public Connection createDBConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/bupadb", "root", "root");
	}

	public void insertEmployee() throws SQLException {
		Statement st = con.createStatement();
		String s = "insert into Employee(sno,name,address,designation) values(1,'viswanath','hyd','PE')";
		int i = st.executeUpdate(s);
		if (i > 0) {
			System.out.println("--Employee is inserted successfully--");
		}
	}

	public void updateEmployee() throws SQLException {
		Statement st = con.createStatement();
		String s = "update Employee set name='viswa' where sno=1";
		int i = st.executeUpdate(s);
		if (i > 0) {
			System.out.println("--Employee is updated successfully--");
		}
	}

	public void selectEmployee() throws SQLException {
		Statement st = con.createStatement();
		String s = "select * from Employee where sno=1";
		ResultSet rs = st.executeQuery(s);
		while (rs.next()) {
			System.out.println("---SNo--" + rs.getInt(1));
			System.out.println("---Name--" + rs.getString(2));
			System.out.println("---Address--" + rs.getString(3));
			System.out.println("---Designation--" + rs.getString(4));
		}
	}

	public void deleteEmployee() throws SQLException {
		Statement st = con.createStatement();
		String s = "delete from Employee where sno=1";
		int i = st.executeUpdate(s);
		if (i > 0) {
			System.out.println("--Employee is deleted successfully--");
		}
	}
}
