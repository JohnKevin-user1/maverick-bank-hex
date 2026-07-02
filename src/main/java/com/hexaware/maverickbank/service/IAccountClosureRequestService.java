package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.AccountClosureRequestDTO;

public interface IAccountClosureRequestService {

	AccountClosureRequestDTO createRequest(AccountClosureRequestDTO dto);

	AccountClosureRequestDTO getRequestById(Integer requestId);

	List<AccountClosureRequestDTO> getAllRequests();

	AccountClosureRequestDTO updateRequestStatus(Integer requestId,String status);

}