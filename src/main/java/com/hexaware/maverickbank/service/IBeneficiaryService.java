package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.BeneficiaryDTO;

public interface IBeneficiaryService {

    BeneficiaryDTO addBeneficiary(BeneficiaryDTO dto);

    BeneficiaryDTO getBeneficiaryById(Integer beneficiaryId);

    List<BeneficiaryDTO> getAllBeneficiaries();

    String deleteBeneficiary(Integer beneficiaryId);
}