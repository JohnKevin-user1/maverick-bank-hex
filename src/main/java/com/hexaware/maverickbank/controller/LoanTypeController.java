package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.LoanTypeDTO;
import com.hexaware.maverickbank.service.ILoanTypeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loan-types")
public class LoanTypeController {

	@Autowired
	private ILoanTypeService loanTypeService;

	@PostMapping("/add")
	public LoanTypeDTO addLoanType(@Valid @RequestBody LoanTypeDTO dto) {

		return loanTypeService.addLoanType(dto);
	}

	@GetMapping("/get/{loanTypeId}")
	public LoanTypeDTO getLoanTypeById(@PathVariable Integer loanTypeId) {

		return loanTypeService.getLoanTypeById(loanTypeId);
	}

	@GetMapping("/getall")
	public List<LoanTypeDTO> getAllLoanTypes() {

		return loanTypeService.getAllLoanTypes();
	}

	@PutMapping("/update/{loanTypeId}")
	public LoanTypeDTO updateLoanType(@PathVariable Integer loanTypeId,
			@Valid @RequestBody LoanTypeDTO dto) {

		return loanTypeService.updateLoanType(loanTypeId, dto);
	}

	@DeleteMapping("/delete/{loanTypeId}")
	public String deleteLoanType(@PathVariable Integer loanTypeId) {

		return loanTypeService.deleteLoanType(loanTypeId);
	}
}	