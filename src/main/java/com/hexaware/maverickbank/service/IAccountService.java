package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.AccountDTO;

public interface IAccountService {

    AccountDTO createAccount(AccountDTO accountDTO);

    AccountDTO getAccountById(Integer accountId);

    List<AccountDTO> getAllAccounts();

    AccountDTO updateAccount(Integer accountId,AccountDTO accountDTO);

    String closeAccount(Integer accountId);
}