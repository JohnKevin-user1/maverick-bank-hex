package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.TransactionDTO;

@SpringBootTest
class TransactionServiceTest {

    @Autowired
    private ITransactionService transactionService;

    @Test
    void testAddTransaction() {

        TransactionDTO transaction = new TransactionDTO();

        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(new BigDecimal("5000"));
        transaction.setRemarks("Cash Deposit");
        transaction.setFromAccountId(1);
        transaction.setToAccountId(1);

        TransactionDTO savedTransaction =
                transactionService.addTransaction(transaction);

        assertNotNull(savedTransaction);
        assertNotNull(savedTransaction.getTransactionId());

        assertEquals("DEPOSIT",
                savedTransaction.getTransactionType());

        assertEquals(new BigDecimal("5000"),
                savedTransaction.getAmount());

        assertEquals("Cash Deposit",
                savedTransaction.getRemarks());

    }

    @Test
    void testGetTransactionById() {

        TransactionDTO transaction =
                transactionService.getTransactionById(1L);

        assertNotNull(transaction);

        assertEquals(1L,
                transaction.getTransactionId());

    }

    @Test
    void testGetAllTransactions() {

        List<TransactionDTO> transactions =
                transactionService.getAllTransactions();

        assertNotNull(transactions);

    }

}