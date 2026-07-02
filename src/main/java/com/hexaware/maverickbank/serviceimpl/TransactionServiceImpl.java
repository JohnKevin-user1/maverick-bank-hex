package com.hexaware.maverickbank.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.TransactionDTO;
import com.hexaware.maverickbank.entity.Account;
import com.hexaware.maverickbank.entity.Transaction;
import com.hexaware.maverickbank.exception.TransactionNotFoundException;
import com.hexaware.maverickbank.repository.AccountRepository;
import com.hexaware.maverickbank.repository.TransactionRepository;
import com.hexaware.maverickbank.service.ITransactionService;

@Service
public class TransactionServiceImpl implements ITransactionService {

	@Autowired
	private TransactionRepository transactionRepo;

	@Autowired
	private AccountRepository accountRepo;

	@Override
	public TransactionDTO addTransaction(TransactionDTO transactionDTO) {

		Transaction transaction = new Transaction();

		transaction.setTransactionType(transactionDTO.getTransactionType());
		transaction.setAmount(transactionDTO.getAmount());
		transaction.setRemarks(transactionDTO.getRemarks());

		transaction.setTransactionDate(LocalDateTime.now());

		if (transactionDTO.getFromAccountId() != null) {

			Account fromAccount = accountRepo
					.findById(transactionDTO.getFromAccountId())
					.orElse(null);

			transaction.setFromAccount(fromAccount);
		}

		if (transactionDTO.getToAccountId() != null) {

			Account toAccount = accountRepo
					.findById(transactionDTO.getToAccountId())
					.orElse(null);

			transaction.setToAccount(toAccount);
		}

		Transaction savedTransaction =
				transactionRepo.save(transaction);

		transactionDTO.setTransactionId(
				savedTransaction.getTransactionId());

		return transactionDTO;
	}

	@Override
	public TransactionDTO getTransactionById(Long transactionId) {

		Transaction transaction = transactionRepo.findById(transactionId)
				.orElseThrow(() -> new TransactionNotFoundException(
						"Transaction Not Found With Id : "
								+ transactionId));

		TransactionDTO dto = new TransactionDTO();

		dto.setTransactionId(transaction.getTransactionId());
		dto.setTransactionType(transaction.getTransactionType());
		dto.setAmount(transaction.getAmount());
		dto.setRemarks(transaction.getRemarks());

		if (transaction.getFromAccount() != null) {

			dto.setFromAccountId(
					transaction.getFromAccount()
							.getAccountId());
		}

		if (transaction.getToAccount() != null) {

			dto.setToAccountId(
					transaction.getToAccount()
							.getAccountId());
		}

		return dto;
	}

	@Override
	public List<TransactionDTO> getAllTransactions() {

		List<Transaction> transactions =
				transactionRepo.findAll();

		List<TransactionDTO> dtoList =
				new ArrayList<>();

		for (Transaction transaction : transactions) {

			TransactionDTO dto =
					new TransactionDTO();

			dto.setTransactionId(
					transaction.getTransactionId());

			dto.setTransactionType(
					transaction.getTransactionType());

			dto.setAmount(
					transaction.getAmount());

			dto.setRemarks(
					transaction.getRemarks());

			if (transaction.getFromAccount() != null) {

				dto.setFromAccountId(transaction.getFromAccount().getAccountId());
			}

			if (transaction.getToAccount() != null) {

				dto.setToAccountId(transaction.getToAccount().getAccountId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}
}