package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.BranchDTO;

public interface IBranchService {

	BranchDTO addBranch(BranchDTO branchDTO);

	BranchDTO getBranchById(Integer branchId);

	List<BranchDTO> getAllBranches();

	BranchDTO updateBranch(Integer branchId,BranchDTO branchDTO);

	String deleteBranch(Integer branchId);

}