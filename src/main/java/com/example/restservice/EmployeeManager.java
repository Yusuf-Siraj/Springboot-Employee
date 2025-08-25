package com.example.restservice;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
    private Employees employees;

    public EmployeeManager() {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Alice", "Smith", "alice.smith@example.com", "Developer"));
        list.add(new Employee(2, "Bob", "Johnson", "bob.johnson@example.com", "Manager"));
        list.add(new Employee(3, "Charlie", "Brown", "charlie.brown@example.com", "Tester"));
        this.employees = new Employees(list);
    }

    public Employees getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.getEmployeeList().add(employee);
    }
}