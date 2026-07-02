package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.AccountDTO;
import com.hexaware.maverickbank.entity.Account;
import com.hexaware.maverickbank.entity.Branch;
import com.hexaware.maverickbank.entity.Customer;
import com.hexaware.maverickbank.exception.AccountNotFoundException;
import com.hexaware.maverickbank.repository.AccountRepository;
import com.hexaware.maverickbank.repository.BranchRepository;
import com.hexaware.maverickbank.repository.CustomerRepository;
import com.hexaware.maverickbank.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService {

	@Autowired
	private AccountRepository accountRepo;

	@Autowired
	private CustomerRepository customerRepo;

	@Autowired
	private BranchRepository branchRepo;

	@Override
	public AccountDTO createAccount(AccountDTO accountDTO) {

		Account account = new Account();

		account.setAccountNumber(accountDTO.getAccountNumber());
		account.setAccountType(accountDTO.getAccountType());
		account.setStatus(accountDTO.getStatus());
		account.setBalance(accountDTO.getBalance());

		if (accountDTO.getCustomerId() != null) {

			Customer customer = customerRepo.findById(accountDTO.getCustomerId())
					.orElse(null);

			account.setCustomer(customer);
		}

		if (accountDTO.getBranchId() != null) {

			Branch branch = branchRepo.findById(accountDTO.getBranchId())
					.orElse(null);

			account.setBranch(branch);
		}

		Account savedAccount = accountRepo.save(account);

		accountDTO.setAccountId(savedAccount.getAccountId());

		return accountDTO;
	}

	@Override
	public AccountDTO getAccountById(Integer accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException(
						"Account Not Found With Id : " + accountId));

		AccountDTO dto = new AccountDTO();

		dto.setAccountId(account.getAccountId());
		dto.setAccountNumber(account.getAccountNumber());
		dto.setAccountType(account.getAccountType());
		dto.setStatus(account.getStatus());
		dto.setBalance(account.getBalance());

		if (account.getCustomer() != null) {
			dto.setCustomerId(account.getCustomer().getCustomerId());
		}

		if (account.getBranch() != null) {
			dto.setBranchId(account.getBranch().getBranchId());
		}

		return dto;
	}

	@Override
	public List<AccountDTO> getAllAccounts() {

		List<Account> accounts = accountRepo.findAll();

		List<AccountDTO> dtoList = new ArrayList<>();

		for (Account account : accounts) {

			AccountDTO dto = new AccountDTO();

			dto.setAccountId(account.getAccountId());
			dto.setAccountNumber(account.getAccountNumber());
			dto.setAccountType(account.getAccountType());
			dto.setStatus(account.getStatus());
			dto.setBalance(account.getBalance());

			if (account.getCustomer() != null) {
				dto.setCustomerId(account.getCustomer().getCustomerId());
			}

			if (account.getBranch() != null) {
				dto.setBranchId(account.getBranch().getBranchId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public AccountDTO updateAccount(Integer accountId, AccountDTO accountDTO) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException(
						"Account Not Found With Id : " + accountId));

		account.setAccountNumber(accountDTO.getAccountNumber());
		account.setAccountType(accountDTO.getAccountType());
		account.setStatus(accountDTO.getStatus());
		account.setBalance(accountDTO.getBalance());

		if (accountDTO.getCustomerId() != null) {

			Customer customer = customerRepo.findById(accountDTO.getCustomerId())
					.orElse(null);

			account.setCustomer(customer);
		}

		if (accountDTO.getBranchId() != null) {

			Branch branch = branchRepo.findById(accountDTO.getBranchId())
					.orElse(null);

			account.setBranch(branch);
		}

		accountRepo.save(account);

		accountDTO.setAccountId(accountId);

		return accountDTO;
	}

	@Override
	public String closeAccount(Integer accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException(
						"Account Not Found With Id : " + accountId));

		account.setStatus("CLOSED");

		accountRepo.save(account);

		return "Account Closed Successfully";
	}
}