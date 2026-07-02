package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.BeneficiaryDTO;
import com.hexaware.maverickbank.service.IBeneficiaryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

	@Autowired
	private IBeneficiaryService beneficiaryService;

	@PostMapping("/add")
	public BeneficiaryDTO addBeneficiary(@Valid @RequestBody BeneficiaryDTO dto) {

		return beneficiaryService.addBeneficiary(dto);
	}

	@GetMapping("/get/{beneficiaryId}")
	public BeneficiaryDTO getBeneficiaryById(@PathVariable Integer beneficiaryId) {

		return beneficiaryService.getBeneficiaryById(beneficiaryId);
	}

	@GetMapping("/getall")
	public List<BeneficiaryDTO> getAllBeneficiaries() {

		return beneficiaryService.getAllBeneficiaries();
	}

	@DeleteMapping("/delete/{beneficiaryId}")
	public String deleteBeneficiary(@PathVariable Integer beneficiaryId) {

		return beneficiaryService.deleteBeneficiary(beneficiaryId);
	}
}