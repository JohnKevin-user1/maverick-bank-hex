package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.BranchDTO;
import com.hexaware.maverickbank.entity.Branch;
import com.hexaware.maverickbank.repository.BranchRepository;
import com.hexaware.maverickbank.service.IBranchService;

@Service
public class BranchServiceImpl implements IBranchService {

	@Autowired
	private BranchRepository branchRepo;

	@Override
	public BranchDTO addBranch(BranchDTO branchDTO) {

		Branch branch = new Branch();

		branch.setBranchName(branchDTO.getBranchName());
		branch.setIfscCode(branchDTO.getIfscCode());
		branch.setAddress(branchDTO.getAddress());
		branch.setCity(branchDTO.getCity());
		branch.setState(branchDTO.getState());

		Branch savedBranch = branchRepo.save(branch);

		branchDTO.setBranchId(savedBranch.getBranchId());

		return branchDTO;
	}

	@Override
	public BranchDTO getBranchById(Integer branchId) {

		Branch branch = branchRepo.findById(branchId)
				.orElseThrow(() ->
					new RuntimeException(
						"Branch Not Found With Id : "
								+ branchId));

		BranchDTO dto = new BranchDTO();

		dto.setBranchId(branch.getBranchId());
		dto.setBranchName(branch.getBranchName());
		dto.setIfscCode(branch.getIfscCode());
		dto.setAddress(branch.getAddress());
		dto.setCity(branch.getCity());
		dto.setState(branch.getState());

		return dto;
	}

	@Override
	public List<BranchDTO> getAllBranches() {

		List<Branch> branches = branchRepo.findAll();

		List<BranchDTO> dtoList = new ArrayList<>();

		for (Branch branch : branches) {

			BranchDTO dto = new BranchDTO();

			dto.setBranchId(branch.getBranchId());
			dto.setBranchName(branch.getBranchName());
			dto.setIfscCode(branch.getIfscCode());
			dto.setAddress(branch.getAddress());
			dto.setCity(branch.getCity());
			dto.setState(branch.getState());

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public BranchDTO updateBranch(Integer branchId,
			BranchDTO branchDTO) {

		Branch branch = branchRepo.findById(branchId)
				.orElseThrow(() ->
					new RuntimeException(
						"Branch Not Found With Id : "
								+ branchId));

		branch.setBranchName(branchDTO.getBranchName());
		branch.setIfscCode(branchDTO.getIfscCode());
		branch.setAddress(branchDTO.getAddress());
		branch.setCity(branchDTO.getCity());
		branch.setState(branchDTO.getState());

		branchRepo.save(branch);

		branchDTO.setBranchId(branchId);

		return branchDTO;
	}

	@Override
	public String deleteBranch(Integer branchId) {

		Branch branch = branchRepo.findById(branchId)
				.orElseThrow(() ->
					new RuntimeException(
						"Branch Not Found With Id : "
								+ branchId));

		branchRepo.delete(branch);

		return "Branch Deleted Successfully";
	}
}