package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.AccountClosureRequestDTO;
import com.hexaware.maverickbank.service.IAccountClosureRequestService;

@RestController
@RequestMapping("/api/account-closure-requests")
public class AccountClosureRequestController {

	@Autowired
	private IAccountClosureRequestService accountClosureRequestService;

	@PostMapping("/add")
	public AccountClosureRequestDTO createRequest(@RequestBody AccountClosureRequestDTO dto) {

		return accountClosureRequestService.createRequest(dto);
	}

	@GetMapping("/get/{requestId}")
	public AccountClosureRequestDTO getRequestById(@PathVariable Integer requestId) {

		return accountClosureRequestService.getRequestById(requestId);
	}

	@GetMapping("/getall")
	public List<AccountClosureRequestDTO> getAllRequests() {

		return accountClosureRequestService.getAllRequests();
	}

	@PutMapping("/status/{requestId}/{status}")
	public AccountClosureRequestDTO updateRequestStatus(@PathVariable Integer requestId,
			@PathVariable String status) {

		return accountClosureRequestService.updateRequestStatus(requestId, status);
	}
}