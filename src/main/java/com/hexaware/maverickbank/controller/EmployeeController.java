package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.EmployeeDTO;
import com.hexaware.maverickbank.service.IEmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private IEmployeeService employeeService;

	@PostMapping("/add")
	public EmployeeDTO addEmployee(@RequestBody EmployeeDTO employeeDTO) {

		return employeeService.addEmployee(employeeDTO);
	}

	@GetMapping("/get/{employeeId}")
	public EmployeeDTO getEmployeeById(@PathVariable Integer employeeId) {

		return employeeService.getEmployeeById(employeeId);
	}

	@GetMapping("/getall")
	public List<EmployeeDTO> getAllEmployees() {

		return employeeService.getAllEmployees();
	}

	@PutMapping("/update/{employeeId}")
	public EmployeeDTO updateEmployee(@PathVariable Integer employeeId, @Valid @RequestBody EmployeeDTO employeeDTO) {

		return employeeService.updateEmployee(employeeId, employeeDTO);
	}

	@DeleteMapping("/delete/{employeeId}")
	public String deleteEmployee(@PathVariable Integer employeeId) {

		return employeeService.deleteEmployee(employeeId);
	}
}