package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.AccountDTO;
import com.hexaware.maverickbank.service.IAccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	@Autowired
	private IAccountService accountService;

	@PostMapping("/add")
	public AccountDTO createAccount(@Valid @RequestBody AccountDTO accountDTO) {

		return accountService.createAccount(accountDTO);
	}

	@GetMapping("/get/{accountId}")
	public AccountDTO getAccountById(@PathVariable Integer accountId) {

		return accountService.getAccountById(accountId);
	}

	@GetMapping("/getall")
	public List<AccountDTO> getAllAccounts() {

		return accountService.getAllAccounts();
	}

	@PutMapping("/update/{accountId}")
	public AccountDTO updateAccount(@PathVariable Integer accountId, @Valid @RequestBody AccountDTO accountDTO) {

		return accountService.updateAccount(accountId, accountDTO);
	}

	@DeleteMapping("/close/{accountId}")
	public String closeAccount(@PathVariable Integer accountId) {

		return accountService.closeAccount(accountId);
	}
}