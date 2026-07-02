package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.CustomerDTO;

public interface ICustomerService {

    CustomerDTO addCustomer(CustomerDTO customerDTO);

    CustomerDTO getCustomerById(Integer customerId);

    List<CustomerDTO> getAllCustomers();

    CustomerDTO updateCustomer(Integer customerId,CustomerDTO customerDTO);

    String deleteCustomer(Integer customerId);
}