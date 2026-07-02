package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.LoanApplicationDTO;
import com.hexaware.maverickbank.service.ILoanApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loan-applications")
public class LoanApplicationController {

	@Autowired
	private ILoanApplicationService loanApplicationService;

	@PostMapping("/apply")
	public LoanApplicationDTO applyLoan(@Valid @RequestBody LoanApplicationDTO dto) {

		return loanApplicationService.applyLoan(dto);
	}

	@GetMapping("/get/{applicationId}")
	public LoanApplicationDTO getApplicationById(@PathVariable Integer applicationId) {

		return loanApplicationService.getApplicationById(applicationId);
	}

	@GetMapping("/getall")
	public List<LoanApplicationDTO> getAllApplications() {

		return loanApplicationService.getAllApplications();
	}

	@PutMapping("/status/{applicationId}/{status}")
	public LoanApplicationDTO updateLoanStatus(@PathVariable Integer applicationId,
			@PathVariable String status) {

		return loanApplicationService.updateLoanStatus(applicationId, status);
	}
}