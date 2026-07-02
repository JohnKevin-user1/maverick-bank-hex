package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.LoanApplicationDTO;

public interface ILoanApplicationService {

    LoanApplicationDTO applyLoan(LoanApplicationDTO dto);

    LoanApplicationDTO getApplicationById(Integer applicationId);

    List<LoanApplicationDTO> getAllApplications();

    LoanApplicationDTO updateLoanStatus(Integer applicationId,String status);
}