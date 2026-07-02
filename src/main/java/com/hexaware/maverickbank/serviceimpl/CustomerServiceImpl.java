package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.CustomerDTO;
import com.hexaware.maverickbank.entity.Customer;
import com.hexaware.maverickbank.entity.User;
import com.hexaware.maverickbank.exception.CustomerNotFoundException;
import com.hexaware.maverickbank.repository.CustomerRepository;
import com.hexaware.maverickbank.repository.UserRepository;
import com.hexaware.maverickbank.service.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private CustomerRepository customerRepo;

	@Autowired
	private UserRepository userRepo;

	@Override
	public CustomerDTO addCustomer(CustomerDTO customerDTO) {

		Customer customer = new Customer();

		customer.setFullName(customerDTO.getFullName());
		customer.setGender(customerDTO.getGender());
		customer.setDob(customerDTO.getDob());
		customer.setAadhaarNumber(customerDTO.getAadhaarNumber());
		customer.setPanNumber(customerDTO.getPanNumber());
		customer.setMobileNumber(customerDTO.getMobileNumber());
		customer.setAddress(customerDTO.getAddress());

		if (customerDTO.getUserId() != null) {

			User user = userRepo.findById(customerDTO.getUserId())
					.orElse(null);

			customer.setUser(user);
		}

		Customer savedCustomer = customerRepo.save(customer);

		customerDTO.setCustomerId(savedCustomer.getCustomerId());

		return customerDTO;
	}

	@Override
	public CustomerDTO getCustomerById(Integer customerId) {

		Customer customer = customerRepo.findById(customerId)
				.orElseThrow(() -> new CustomerNotFoundException(
						"Customer Not Found With Id : " + customerId));

		CustomerDTO dto = new CustomerDTO();

		dto.setCustomerId(customer.getCustomerId());
		dto.setFullName(customer.getFullName());
		dto.setGender(customer.getGender());
		dto.setDob(customer.getDob());
		dto.setAadhaarNumber(customer.getAadhaarNumber());
		dto.setPanNumber(customer.getPanNumber());
		dto.setMobileNumber(customer.getMobileNumber());
		dto.setAddress(customer.getAddress());

		if (customer.getUser() != null) {
			dto.setUserId(customer.getUser().getUserId());
		}

		return dto;
	}

	@Override
	public List<CustomerDTO> getAllCustomers() {

		List<Customer> customers = customerRepo.findAll();

		List<CustomerDTO> dtoList = new ArrayList<>();

		for (Customer customer : customers) {

			CustomerDTO dto = new CustomerDTO();

			dto.setCustomerId(customer.getCustomerId());
			dto.setFullName(customer.getFullName());
			dto.setGender(customer.getGender());
			dto.setDob(customer.getDob());
			dto.setAadhaarNumber(customer.getAadhaarNumber());
			dto.setPanNumber(customer.getPanNumber());
			dto.setMobileNumber(customer.getMobileNumber());
			dto.setAddress(customer.getAddress());

			if (customer.getUser() != null) {
				dto.setUserId(customer.getUser().getUserId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public CustomerDTO updateCustomer(Integer customerId,CustomerDTO customerDTO) {

		Customer customer = customerRepo.findById(customerId)
				.orElseThrow(() -> new CustomerNotFoundException(
						"Customer Not Found With Id : " + customerId));

		customer.setFullName(customerDTO.getFullName());
		customer.setGender(customerDTO.getGender());
		customer.setDob(customerDTO.getDob());
		customer.setAadhaarNumber(customerDTO.getAadhaarNumber());
		customer.setPanNumber(customerDTO.getPanNumber());
		customer.setMobileNumber(customerDTO.getMobileNumber());
		customer.setAddress(customerDTO.getAddress());

		customerRepo.save(customer);

		customerDTO.setCustomerId(customerId);

		return customerDTO;
	}

	@Override
	public String deleteCustomer(Integer customerId) {

		Customer customer = customerRepo.findById(customerId)
				.orElseThrow(() -> new CustomerNotFoundException(
						"Customer Not Found With Id : " + customerId));

		customerRepo.delete(customer);

		return "Customer Deleted Successfully";
	}
}