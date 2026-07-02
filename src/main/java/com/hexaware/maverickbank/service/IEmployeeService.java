package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.EmployeeDTO;

public interface IEmployeeService {

    EmployeeDTO addEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO getEmployeeById(Integer employeeId);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO updateEmployee(Integer employeeId,EmployeeDTO employeeDTO);

    String deleteEmployee(Integer employeeId);
}