package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.LoanTypeDTO;

public interface ILoanTypeService {

	LoanTypeDTO addLoanType(LoanTypeDTO dto);

	LoanTypeDTO getLoanTypeById(Integer loanTypeId);

	List<LoanTypeDTO> getAllLoanTypes();

	LoanTypeDTO updateLoanType(Integer loanTypeId,LoanTypeDTO dto);

	String deleteLoanType(Integer loanTypeId);

}