package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.LoanTypeDTO;
import com.hexaware.maverickbank.entity.LoanType;
import com.hexaware.maverickbank.exception.LoanTypeNotFoundException;
import com.hexaware.maverickbank.repository.LoanTypeRepository;
import com.hexaware.maverickbank.service.ILoanTypeService;

@Service
public class LoanTypeServiceImpl implements ILoanTypeService {

	@Autowired
	private LoanTypeRepository loanTypeRepo;

	@Override
	public LoanTypeDTO addLoanType(LoanTypeDTO dto) {

		LoanType loanType = new LoanType();

		loanType.setLoanName(dto.getLoanName());
		loanType.setInterestRate(dto.getInterestRate());
		loanType.setMaxAmount(dto.getMaxAmount());
		loanType.setTenureMonths(dto.getTenureMonths());

		LoanType savedLoanType = loanTypeRepo.save(loanType);

		dto.setLoanTypeId(savedLoanType.getLoanTypeId());

		return dto;
	}

	@Override
	public LoanTypeDTO getLoanTypeById(Integer loanTypeId) {

		LoanType loanType = loanTypeRepo.findById(loanTypeId)
				.orElseThrow(() -> new LoanTypeNotFoundException(
						"Loan Type Not Found With Id : " + loanTypeId));

		LoanTypeDTO dto = new LoanTypeDTO();

		dto.setLoanTypeId(loanType.getLoanTypeId());
		dto.setLoanName(loanType.getLoanName());
		dto.setInterestRate(loanType.getInterestRate());
		dto.setMaxAmount(loanType.getMaxAmount());
		dto.setTenureMonths(loanType.getTenureMonths());

		return dto;
	}

	@Override
	public List<LoanTypeDTO> getAllLoanTypes() {

		List<LoanType> loanTypes = loanTypeRepo.findAll();

		List<LoanTypeDTO> dtoList = new ArrayList<>();

		for (LoanType loanType : loanTypes) {

			LoanTypeDTO dto = new LoanTypeDTO();

			dto.setLoanTypeId(loanType.getLoanTypeId());
			dto.setLoanName(loanType.getLoanName());
			dto.setInterestRate(loanType.getInterestRate());
			dto.setMaxAmount(loanType.getMaxAmount());
			dto.setTenureMonths(loanType.getTenureMonths());

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public LoanTypeDTO updateLoanType(Integer loanTypeId, LoanTypeDTO dto) {

		LoanType loanType = loanTypeRepo.findById(loanTypeId)
				.orElseThrow(() -> new LoanTypeNotFoundException(
						"Loan Type Not Found With Id : " + loanTypeId));

		loanType.setLoanName(dto.getLoanName());
		loanType.setInterestRate(dto.getInterestRate());
		loanType.setMaxAmount(dto.getMaxAmount());
		loanType.setTenureMonths(dto.getTenureMonths());

		loanTypeRepo.save(loanType);

		dto.setLoanTypeId(loanTypeId);

		return dto;
	}

	@Override
	public String deleteLoanType(Integer loanTypeId) {

		LoanType loanType = loanTypeRepo.findById(loanTypeId)
				.orElseThrow(() -> new LoanTypeNotFoundException(
						"Loan Type Not Found With Id : " + loanTypeId));

		loanTypeRepo.delete(loanType);

		return "Loan Type Deleted Successfully";
	}
}