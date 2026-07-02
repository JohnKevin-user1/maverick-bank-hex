package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.TransactionDTO;
import com.hexaware.maverickbank.service.ITransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	@Autowired
	private ITransactionService transactionService;

	@PostMapping("/add")
	public TransactionDTO addTransaction(@Valid @RequestBody TransactionDTO transactionDTO) {

		return transactionService.addTransaction(transactionDTO);
	}

	@GetMapping("/get/{transactionId}")
	public TransactionDTO getTransactionById(@PathVariable Long transactionId) {

		return transactionService.getTransactionById(transactionId);
	}

	@GetMapping("/getall")
	public List<TransactionDTO> getAllTransactions() {

		return transactionService.getAllTransactions();
	}
}