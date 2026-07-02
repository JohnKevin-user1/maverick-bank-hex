package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.AccountDTO;

@SpringBootTest
class AccountServiceTest {

    @Autowired
    private IAccountService accountService;

    @Test
    void testCreateAccount() {

        AccountDTO account = new AccountDTO();

        account.setAccountNumber("ACC10001");
        account.setAccountType("SAVINGS");
        account.setStatus("ACTIVE");
        account.setBalance(new BigDecimal("5000"));
        account.setCustomerId(1);
        account.setBranchId(2);

        AccountDTO savedAccount = accountService.createAccount(account);

        assertNotNull(savedAccount);
        assertNotNull(savedAccount.getAccountId());

        assertEquals("ACC10001", savedAccount.getAccountNumber());
        assertEquals("SAVINGS", savedAccount.getAccountType());
        assertEquals("ACTIVE", savedAccount.getStatus());

    }

    @Test
    void testGetAccountById() {

        AccountDTO account = accountService.getAccountById(1);

        assertNotNull(account);
        assertEquals(1, account.getAccountId());

    }

    @Test
    void testGetAllAccounts() {

        List<AccountDTO> accounts = accountService.getAllAccounts();

        assertNotNull(accounts);

    }

    @Test
    void testUpdateAccount() {

        AccountDTO account = new AccountDTO();

        account.setAccountNumber("ACC99999");
        account.setAccountType("CURRENT");
        account.setStatus("ACTIVE");
        account.setBalance(new BigDecimal("10000"));
        account.setCustomerId(1);
        account.setBranchId(2);

        AccountDTO updatedAccount =
                accountService.updateAccount(1, account);

        assertEquals("ACC99999", updatedAccount.getAccountNumber());
        assertEquals("CURRENT", updatedAccount.getAccountType());
        assertEquals("ACTIVE", updatedAccount.getStatus());

    }

    @Test
    void testCloseAccount() {

        String result = accountService.closeAccount(1);

        assertEquals("Account Closed Successfully", result);

    }

}