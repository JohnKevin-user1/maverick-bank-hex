package com.hexaware.maverickbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.maverickbank.entity.Branch;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Integer> {

}
