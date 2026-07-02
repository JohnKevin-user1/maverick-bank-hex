package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.CustomerDTO;
import com.hexaware.maverickbank.service.ICustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	@Autowired
	private ICustomerService customerService;

	@PostMapping("/add")
	public CustomerDTO addCustomer(@Valid @RequestBody CustomerDTO customerDTO) {

		return customerService.addCustomer(customerDTO);
	}

	@GetMapping("/get/{customerId}")
	public CustomerDTO getCustomerById(@PathVariable Integer customerId) {

		return customerService.getCustomerById(customerId);
	}

	@GetMapping("/getall")
	public List<CustomerDTO> getAllCustomers() {

		return customerService.getAllCustomers();
	}

	@PutMapping("/update/{customerId}")
	public CustomerDTO updateCustomer(@PathVariable Integer customerId,
			@Valid @RequestBody CustomerDTO customerDTO) {

		return customerService.updateCustomer(customerId, customerDTO);
	}

	@DeleteMapping("/delete/{customerId}")
	public String deleteCustomer(@PathVariable Integer customerId) {

		return customerService.deleteCustomer(customerId);
	}
}