package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.BranchDTO;
import com.hexaware.maverickbank.service.IBranchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

	@Autowired
	private IBranchService branchService;

	@PostMapping("/add")
	public BranchDTO addBranch(@Valid @RequestBody BranchDTO branchDTO) {

		return branchService.addBranch(branchDTO);
	}

	@GetMapping("/get/{branchId}")
	public BranchDTO getBranchById(@PathVariable Integer branchId) {

		return branchService.getBranchById(branchId);
	}

	@GetMapping("/getall")
	public List<BranchDTO> getAllBranches() {

		return branchService.getAllBranches();
	}

	@PutMapping("/update/{branchId}")
	public BranchDTO updateBranch(@PathVariable Integer branchId, @Valid @RequestBody BranchDTO branchDTO) {

		return branchService.updateBranch(branchId, branchDTO);
	}

	@DeleteMapping("/delete/{branchId}")
	public String deleteBranch(@PathVariable Integer branchId) {

		return branchService.deleteBranch(branchId);
	}
}