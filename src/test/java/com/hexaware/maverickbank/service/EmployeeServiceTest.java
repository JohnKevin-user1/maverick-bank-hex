package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.EmployeeDTO;

@SpringBootTest
class EmployeeServiceTest {

    @Autowired
    private IEmployeeService employeeService;

    @Test
    void testAddEmployee() {

        EmployeeDTO employee = new EmployeeDTO();

        employee.setEmployeeName("John Kevin");
        employee.setDesignation("Manager");
        employee.setContactNumber("9876543210");
        employee.setUserId(1);

        EmployeeDTO savedEmployee = employeeService.addEmployee(employee);

        assertNotNull(savedEmployee);
        assertNotNull(savedEmployee.getEmployeeId());

        assertEquals("John Kevin", savedEmployee.getEmployeeName());
        assertEquals("Manager", savedEmployee.getDesignation());
        assertEquals("9876543210", savedEmployee.getContactNumber());

    }

    @Test
    void testGetEmployeeById() {

        EmployeeDTO employee = employeeService.getEmployeeById(1);

        assertNotNull(employee);
        assertEquals(1, employee.getEmployeeId());

    }

    @Test
    void testGetAllEmployees() {

        List<EmployeeDTO> employees = employeeService.getAllEmployees();

        assertNotNull(employees);

    }

    @Test
    void testUpdateEmployee() {

        EmployeeDTO employee = new EmployeeDTO();

        employee.setEmployeeName("Updated Employee");
        employee.setDesignation("Senior Manager");
        employee.setContactNumber("9999999999");
        employee.setUserId(1);

        EmployeeDTO updatedEmployee = employeeService.updateEmployee(1, employee);

        assertEquals("Updated Employee", updatedEmployee.getEmployeeName());
        assertEquals("Senior Manager", updatedEmployee.getDesignation());
        assertEquals("9999999999", updatedEmployee.getContactNumber());

    }

    @Test
    void testDeleteEmployee() {

        EmployeeDTO employee = new EmployeeDTO();

        employee.setEmployeeName("Delete Employee");
        employee.setDesignation("Cashier");
        employee.setContactNumber("8888888888");
        employee.setUserId(1);

        EmployeeDTO savedEmployee = employeeService.addEmployee(employee);

        String result = employeeService.deleteEmployee(savedEmployee.getEmployeeId());

        assertEquals("Employee Deleted Successfully", result);

    }

}