package com.example.restservice;


import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeManagerTest {
    @Test
    void testGetEmployees() {
        EmployeeManager manager = new EmployeeManager();
        Employees employees = manager.getEmployees();

        assertNotNull(employees);
        assertTrue(Employees.getEmployeeList().size()>=3);

    }
    @Test
    void testAddEmployee(){
        EmployeeManager manager = new EmployeeManager();
        Employee newEmp = new Employee(67,"TEST","TEST","TEST@TEST","TESTINTERN");
        manager.addEmployee(newEmp);

        List<Employee> List = Employees.getEmployeeList();
        assertTrue(List.contains(newEmp), "New employee should be added to the list");
    }
}
