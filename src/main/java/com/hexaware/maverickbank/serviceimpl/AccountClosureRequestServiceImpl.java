package com.hexaware.maverickbank.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.AccountClosureRequestDTO;
import com.hexaware.maverickbank.entity.Account;
import com.hexaware.maverickbank.entity.AccountClosureRequest;
import com.hexaware.maverickbank.entity.Customer;
import com.hexaware.maverickbank.entity.Employee;
import com.hexaware.maverickbank.exception.AccountClosureRequestNotFoundException;
import com.hexaware.maverickbank.repository.AccountClosureRequestRepository;
import com.hexaware.maverickbank.repository.AccountRepository;
import com.hexaware.maverickbank.repository.CustomerRepository;
import com.hexaware.maverickbank.repository.EmployeeRepository;
import com.hexaware.maverickbank.service.IAccountClosureRequestService;

@Service
public class AccountClosureRequestServiceImpl implements IAccountClosureRequestService {

	@Autowired
	private AccountClosureRequestRepository requestRepo;

	@Autowired
	private AccountRepository accountRepo;

	@Autowired
	private CustomerRepository customerRepo;

	@Autowired
	private EmployeeRepository employeeRepo;

	@Override
	public AccountClosureRequestDTO createRequest(AccountClosureRequestDTO dto) {

		AccountClosureRequest request = new AccountClosureRequest();

		request.setReason(dto.getReason());
		request.setStatus(dto.getStatus());

		request.setRequestDate(LocalDateTime.now());

		if (dto.getAccountId() != null) {

			Account account = accountRepo.findById(dto.getAccountId())
					.orElse(null);

			request.setAccount(account);
		}

		if (dto.getCustomerId() != null) {

			Customer customer = customerRepo.findById(dto.getCustomerId())
					.orElse(null);

			request.setCustomer(customer);
		}

		if (dto.getReviewedBy() != null) {

			Employee employee = employeeRepo.findById(dto.getReviewedBy())
					.orElse(null);

			request.setReviewedBy(employee);
		}

		AccountClosureRequest savedRequest = requestRepo.save(request);

		dto.setRequestId(savedRequest.getRequestId());

		return dto;
	}

	@Override
	public AccountClosureRequestDTO getRequestById(Integer requestId) {

		AccountClosureRequest request = requestRepo.findById(requestId)
				.orElseThrow(() -> new AccountClosureRequestNotFoundException(
						"Account Closure Request Not Found With Id : " + requestId));

		AccountClosureRequestDTO dto = new AccountClosureRequestDTO();

		dto.setRequestId(request.getRequestId());
		dto.setReason(request.getReason());
		dto.setStatus(request.getStatus());

		if (request.getAccount() != null) {
			dto.setAccountId(request.getAccount().getAccountId());
		}

		if (request.getCustomer() != null) {
			dto.setCustomerId(request.getCustomer().getCustomerId());
		}

		if (request.getReviewedBy() != null) {
			dto.setReviewedBy(request.getReviewedBy().getEmployeeId());
		}

		return dto;
	}

	@Override
	public List<AccountClosureRequestDTO> getAllRequests() {

		List<AccountClosureRequest> requests = requestRepo.findAll();

		List<AccountClosureRequestDTO> dtoList = new ArrayList<>();

		for (AccountClosureRequest request : requests) {

			AccountClosureRequestDTO dto = new AccountClosureRequestDTO();

			dto.setRequestId(request.getRequestId());
			dto.setReason(request.getReason());
			dto.setStatus(request.getStatus());

			if (request.getAccount() != null) {
				dto.setAccountId(request.getAccount().getAccountId());
			}

			if (request.getCustomer() != null) {
				dto.setCustomerId(request.getCustomer().getCustomerId());
			}

			if (request.getReviewedBy() != null) {
				dto.setReviewedBy(request.getReviewedBy().getEmployeeId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public AccountClosureRequestDTO updateRequestStatus(Integer requestId, String status) {

		AccountClosureRequest request = requestRepo.findById(requestId)
				.orElseThrow(() -> new AccountClosureRequestNotFoundException(
						"Account Closure Request Not Found With Id : " + requestId));

		request.setStatus(status);

		requestRepo.save(request);

		AccountClosureRequestDTO dto = new AccountClosureRequestDTO();

		dto.setRequestId(request.getRequestId());
		dto.setReason(request.getReason());
		dto.setStatus(request.getStatus());

		if (request.getAccount() != null) {
			dto.setAccountId(request.getAccount().getAccountId());
		}

		if (request.getCustomer() != null) {
			dto.setCustomerId(request.getCustomer().getCustomerId());
		}

		if (request.getReviewedBy() != null) {
			dto.setReviewedBy(request.getReviewedBy().getEmployeeId());
		}

		return dto;
	}
}