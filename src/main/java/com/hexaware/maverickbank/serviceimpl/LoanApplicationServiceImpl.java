package com.hexaware.maverickbank.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.LoanApplicationDTO;
import com.hexaware.maverickbank.entity.Customer;
import com.hexaware.maverickbank.entity.LoanApplication;
import com.hexaware.maverickbank.entity.LoanType;
import com.hexaware.maverickbank.exception.LoanApplicationNotFoundException;
import com.hexaware.maverickbank.repository.CustomerRepository;
import com.hexaware.maverickbank.repository.LoanApplicationRepository;
import com.hexaware.maverickbank.repository.LoanTypeRepository;
import com.hexaware.maverickbank.service.ILoanApplicationService;

@Service
public class LoanApplicationServiceImpl implements ILoanApplicationService {

	@Autowired
	private LoanApplicationRepository loanApplicationRepo;

	@Autowired
	private CustomerRepository customerRepo;

	@Autowired
	private LoanTypeRepository loanTypeRepo;

	@Override
	public LoanApplicationDTO applyLoan(LoanApplicationDTO dto) {

		LoanApplication application = new LoanApplication();

		application.setRequestedAmount(dto.getRequestedAmount());
		application.setPurpose(dto.getPurpose());
		application.setStatus("PENDING");

		application.setApplicationDate(LocalDateTime.now());

		if (dto.getCustomerId() != null) {

			Customer customer = customerRepo.findById(dto.getCustomerId())
					.orElse(null);

			application.setCustomer(customer);
		}

		if (dto.getLoanTypeId() != null) {

			LoanType loanType = loanTypeRepo.findById(dto.getLoanTypeId())
					.orElse(null);

			application.setLoanType(loanType);
		}

		LoanApplication savedApplication =
				loanApplicationRepo.save(application);

		dto.setApplicationId(savedApplication.getApplicationId());

		return dto;
	}

	@Override
	public LoanApplicationDTO getApplicationById(Integer applicationId) {

		LoanApplication application = loanApplicationRepo.findById(applicationId)
				.orElseThrow(() -> new LoanApplicationNotFoundException(
						"Loan Application Not Found With Id : " + applicationId));

		LoanApplicationDTO dto = new LoanApplicationDTO();

		dto.setApplicationId(application.getApplicationId());
		dto.setRequestedAmount(application.getRequestedAmount());
		dto.setPurpose(application.getPurpose());
		dto.setStatus(application.getStatus());

		if (application.getCustomer() != null) {
			dto.setCustomerId(application.getCustomer().getCustomerId());
		}

		if (application.getLoanType() != null) {
			dto.setLoanTypeId(application.getLoanType().getLoanTypeId());
		}

		return dto;
	}

	@Override
	public List<LoanApplicationDTO> getAllApplications() {

		List<LoanApplication> applications =
				loanApplicationRepo.findAll();

		List<LoanApplicationDTO> dtoList =
				new ArrayList<>();

		for (LoanApplication application : applications) {

			LoanApplicationDTO dto =
					new LoanApplicationDTO();

			dto.setApplicationId(application.getApplicationId());
			dto.setRequestedAmount(application.getRequestedAmount());
			dto.setPurpose(application.getPurpose());
			dto.setStatus(application.getStatus());

			if (application.getCustomer() != null) {
				dto.setCustomerId(
						application.getCustomer().getCustomerId());
			}

			if (application.getLoanType() != null) {
				dto.setLoanTypeId(
						application.getLoanType().getLoanTypeId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public LoanApplicationDTO updateLoanStatus(Integer applicationId, String status) {

		LoanApplication application = loanApplicationRepo.findById(applicationId)
				.orElseThrow(() -> new LoanApplicationNotFoundException(
						"Loan Application Not Found With Id : " + applicationId));

		application.setStatus(status);

		loanApplicationRepo.save(application);

		LoanApplicationDTO dto = new LoanApplicationDTO();

		dto.setApplicationId(application.getApplicationId());
		dto.setRequestedAmount(application.getRequestedAmount());
		dto.setPurpose(application.getPurpose());
		dto.setStatus(application.getStatus());

		if (application.getCustomer() != null) {
			dto.setCustomerId(application.getCustomer().getCustomerId());
		}

		if (application.getLoanType() != null) {
			dto.setLoanTypeId(application.getLoanType().getLoanTypeId());
		}

		return dto;
	}
}