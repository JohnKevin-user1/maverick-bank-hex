package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.CustomerDTO;

@SpringBootTest
class CustomerServiceTest {

    @Autowired
    private ICustomerService customerService;

    @Test
    void testAddCustomer() {

        CustomerDTO customer = new CustomerDTO();

        customer.setFullName("John Kevin");
        customer.setGender("Male");
        customer.setDob(LocalDate.of(2002, 5, 15));
        customer.setAadhaarNumber("987654321012");
        customer.setPanNumber("ABCDE1234F");
        customer.setMobileNumber("9876543210");
        customer.setAddress("Chennai");
        customer.setUserId(1);

        CustomerDTO savedCustomer = customerService.addCustomer(customer);

        assertNotNull(savedCustomer);
        assertNotNull(savedCustomer.getCustomerId());

        assertEquals("John Kevin", savedCustomer.getFullName());
        assertEquals("Male", savedCustomer.getGender());
        assertEquals("ABCDE1234F", savedCustomer.getPanNumber());

    }

    @Test
    void testGetCustomerById() {

        CustomerDTO customer = customerService.getCustomerById(1);

        assertNotNull(customer);
        assertEquals(1, customer.getCustomerId());

    }

    @Test
    void testGetAllCustomers() {

        List<CustomerDTO> customers = customerService.getAllCustomers();

        assertNotNull(customers);

    }

    @Test
    void testUpdateCustomer() {

        CustomerDTO customer = new CustomerDTO();

        customer.setFullName("Updated Customer");
        customer.setGender("Male");
        customer.setDob(LocalDate.of(2001, 10, 20));
        customer.setAadhaarNumber("999999999999");
        customer.setPanNumber("PQRSX1234Z");
        customer.setMobileNumber("9999999999");
        customer.setAddress("Coimbatore");

        CustomerDTO updatedCustomer = customerService.updateCustomer(1, customer);

        assertEquals("Updated Customer", updatedCustomer.getFullName());
        assertEquals("Coimbatore", updatedCustomer.getAddress());

    }

    @Test
    void testDeleteCustomer() {

        CustomerDTO customer = new CustomerDTO();

        customer.setFullName("Delete Customer");
        customer.setGender("Female");
        customer.setDob(LocalDate.of(2000, 1, 1));
        customer.setAadhaarNumber("888888888888");
        customer.setPanNumber("DELETE1234");
        customer.setMobileNumber("8888888888");
        customer.setAddress("Madurai");
        customer.setUserId(1);

        CustomerDTO savedCustomer = customerService.addCustomer(customer);

        String result = customerService.deleteCustomer(savedCustomer.getCustomerId());

        assertEquals("Customer Deleted Successfully", result);

    }

}