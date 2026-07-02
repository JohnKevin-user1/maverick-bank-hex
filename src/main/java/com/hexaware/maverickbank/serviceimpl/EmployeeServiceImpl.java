package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.EmployeeDTO;
import com.hexaware.maverickbank.entity.Employee;
import com.hexaware.maverickbank.entity.User;
import com.hexaware.maverickbank.exception.EmployeeNotFoundException;
import com.hexaware.maverickbank.repository.EmployeeRepository;
import com.hexaware.maverickbank.repository.UserRepository;
import com.hexaware.maverickbank.service.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private EmployeeRepository employeeRepo;

	@Autowired
	private UserRepository userRepo;

	@Override
	public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {

		Employee employee = new Employee();

		employee.setEmployeeName(employeeDTO.getEmployeeName());
		employee.setDesignation(employeeDTO.getDesignation());
		employee.setContactNumber(employeeDTO.getContactNumber());

		if (employeeDTO.getUserId() != null) {

			User user = userRepo.findById(employeeDTO.getUserId())
					.orElse(null);

			employee.setUser(user);
		}

		Employee savedEmployee = employeeRepo.save(employee);

		employeeDTO.setEmployeeId(savedEmployee.getEmployeeId());

		return employeeDTO;
	}

	@Override
	public EmployeeDTO getEmployeeById(Integer employeeId) {

		Employee employee = employeeRepo.findById(employeeId)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee Not Found With Id : " + employeeId));

		EmployeeDTO dto = new EmployeeDTO();

		dto.setEmployeeId(employee.getEmployeeId());
		dto.setEmployeeName(employee.getEmployeeName());
		dto.setDesignation(employee.getDesignation());
		dto.setContactNumber(employee.getContactNumber());

		if (employee.getUser() != null) {
			dto.setUserId(employee.getUser().getUserId());
		}

		return dto;
	}

	@Override
	public List<EmployeeDTO> getAllEmployees() {

		List<Employee> employees = employeeRepo.findAll();

		List<EmployeeDTO> dtoList = new ArrayList<>();

		for (Employee employee : employees) {

			EmployeeDTO dto = new EmployeeDTO();

			dto.setEmployeeId(employee.getEmployeeId());
			dto.setEmployeeName(employee.getEmployeeName());
			dto.setDesignation(employee.getDesignation());
			dto.setContactNumber(employee.getContactNumber());

			if (employee.getUser() != null) {
				dto.setUserId(employee.getUser().getUserId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public EmployeeDTO updateEmployee(Integer employeeId, EmployeeDTO employeeDTO) {

		Employee employee = employeeRepo.findById(employeeId)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee Not Found With Id : " + employeeId));

		employee.setEmployeeName(employeeDTO.getEmployeeName());
		employee.setDesignation(employeeDTO.getDesignation());
		employee.setContactNumber(employeeDTO.getContactNumber());

		if (employeeDTO.getUserId() != null) {

			User user = userRepo.findById(employeeDTO.getUserId())
					.orElse(null);

			employee.setUser(user);
		}

		employeeRepo.save(employee);

		employeeDTO.setEmployeeId(employeeId);

		return employeeDTO;
	}

	@Override
	public String deleteEmployee(Integer employeeId) {

		Employee employee = employeeRepo.findById(employeeId)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee Not Found With Id : " + employeeId));

		employeeRepo.delete(employee);

		return "Employee Deleted Successfully";
	}
}