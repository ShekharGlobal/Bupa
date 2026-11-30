package com.bupa.dao;

public class EmployeeService {
	
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();

    public void addEmployee(Employee employee) {
        employeeDAO.addEmployee(employee);
    }

    public Employee getEmployee(int id) {
        return employeeDAO.getEmployee(id);
    }

    public void updateEmployee(Employee employee) {
        employeeDAO.updateEmployee(employee);
    }

    public void deleteEmployee(int id) {
        employeeDAO.deleteEmployee(id);
    }

    public void printAllEmployees() {
        for (Employee employee : employeeDAO.getAllEmployees()) {
            System.out.println(employee);
        }
    }
}
