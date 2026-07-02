package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.BeneficiaryDTO;
import com.hexaware.maverickbank.entity.Beneficiary;
import com.hexaware.maverickbank.entity.Customer;
import com.hexaware.maverickbank.exception.BeneficiaryNotFoundException;
import com.hexaware.maverickbank.repository.BeneficiaryRepository;
import com.hexaware.maverickbank.repository.CustomerRepository;
import com.hexaware.maverickbank.service.IBeneficiaryService;

@Service
public class BeneficiaryServiceImpl implements IBeneficiaryService {

	@Autowired
	private BeneficiaryRepository beneficiaryRepo;

	@Autowired
	private CustomerRepository customerRepo;

	@Override
	public BeneficiaryDTO addBeneficiary(BeneficiaryDTO dto) {

		Beneficiary beneficiary = new Beneficiary();

		beneficiary.setBeneficiaryName(dto.getBeneficiaryName());
		beneficiary.setAccountNumber(dto.getAccountNumber());
		beneficiary.setBankName(dto.getBankName());
		beneficiary.setBranchName(dto.getBranchName());
		beneficiary.setIfscCode(dto.getIfscCode());

		if (dto.getCustomerId() != null) {

			Customer customer = customerRepo.findById(dto.getCustomerId())
					.orElse(null);

			beneficiary.setCustomer(customer);
		}

		Beneficiary savedBeneficiary = beneficiaryRepo.save(beneficiary);

		dto.setBeneficiaryId(savedBeneficiary.getBeneficiaryId());

		return dto;
	}

	@Override
	public BeneficiaryDTO getBeneficiaryById(Integer beneficiaryId) {

		Beneficiary beneficiary = beneficiaryRepo.findById(beneficiaryId)
				.orElseThrow(() -> new BeneficiaryNotFoundException(
						"Beneficiary Not Found With Id : " + beneficiaryId));

		BeneficiaryDTO dto = new BeneficiaryDTO();

		dto.setBeneficiaryId(beneficiary.getBeneficiaryId());
		dto.setBeneficiaryName(beneficiary.getBeneficiaryName());
		dto.setAccountNumber(beneficiary.getAccountNumber());
		dto.setBankName(beneficiary.getBankName());
		dto.setBranchName(beneficiary.getBranchName());
		dto.setIfscCode(beneficiary.getIfscCode());

		if (beneficiary.getCustomer() != null) {
			dto.setCustomerId(beneficiary.getCustomer().getCustomerId());
		}

		return dto;
	}

	@Override
	public List<BeneficiaryDTO> getAllBeneficiaries() {

		List<Beneficiary> beneficiaries = beneficiaryRepo.findAll();

		List<BeneficiaryDTO> dtoList = new ArrayList<>();

		for (Beneficiary beneficiary : beneficiaries) {

			BeneficiaryDTO dto = new BeneficiaryDTO();

			dto.setBeneficiaryId(beneficiary.getBeneficiaryId());
			dto.setBeneficiaryName(beneficiary.getBeneficiaryName());
			dto.setAccountNumber(beneficiary.getAccountNumber());
			dto.setBankName(beneficiary.getBankName());
			dto.setBranchName(beneficiary.getBranchName());
			dto.setIfscCode(beneficiary.getIfscCode());

			if (beneficiary.getCustomer() != null) {
				dto.setCustomerId(beneficiary.getCustomer().getCustomerId());
			}

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public String deleteBeneficiary(Integer beneficiaryId) {

		Beneficiary beneficiary = beneficiaryRepo.findById(beneficiaryId)
				.orElseThrow(() -> new BeneficiaryNotFoundException(
						"Beneficiary Not Found With Id : " + beneficiaryId));

		beneficiaryRepo.delete(beneficiary);

		return "Beneficiary Deleted Successfully";
	}
}