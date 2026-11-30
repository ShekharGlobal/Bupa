package com.bupa.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {
	
	private static final String URL = "jdbc:mysql://localhost:3306/bupadb";
	private static final String USER = "root";
	private static final String PASSWORD = "root";
	private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

	private Connection getConnection() throws SQLException, ClassNotFoundException {
		Class.forName(DRIVER_CLASS);
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	public void addEmployee(Employee employee) {
		String query = "INSERT INTO emp(id, fname, lname) VALUES (?, ?, ?)";
		try {
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, employee.getId());
			ps.setString(2, employee.getFname());
			ps.setString(3, employee.getLname());
			ps.executeUpdate();
			System.out.println("Records addeded Successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Employee getEmployee(int id) {
		String query = "SELECT * FROM emp WHERE id = ?";
		Employee employee = null;
		try {
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				employee = new Employee(rs.getInt("id"), rs.getString("fname"), rs.getString("lname"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}

	public List<Employee> getAllEmployees() {
		String query = "SELECT * FROM emp";
		List<Employee> employees = new ArrayList<Employee>();
		try {
			Connection con = getConnection();

			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				employees.add(new Employee(rs.getInt("id"), rs.getString("fname"), rs.getString("lname")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public void updateEmployee(Employee employee) {
		String query = "UPDATE emp SET fname = ?, lname = ? WHERE id = ?";
		try {
			Connection con = getConnection();

			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, employee.getFname());
			ps.setString(2, employee.getLname());
			ps.setInt(3, employee.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// @Override
	public void deleteEmployee(int id) {
		String query = "DELETE FROM emp WHERE id = ?";
		try {
			Connection con = getConnection();

			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
