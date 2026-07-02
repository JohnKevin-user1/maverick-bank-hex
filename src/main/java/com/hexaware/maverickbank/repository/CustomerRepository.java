package com.hexaware.maverickbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.maverickbank.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}