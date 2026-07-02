package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.TransactionDTO;

public interface ITransactionService {

    TransactionDTO addTransaction(TransactionDTO transactionDTO);

    TransactionDTO getTransactionById(Long transactionId);

    List<TransactionDTO> getAllTransactions();

}