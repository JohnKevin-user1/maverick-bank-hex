package com.hexaware.maverickbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.maverickbank.entity.AccountClosureRequest;

@Repository
public interface AccountClosureRequestRepository extends JpaRepository<AccountClosureRequest, Integer> {

}
