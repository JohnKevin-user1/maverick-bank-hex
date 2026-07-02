package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.BeneficiaryDTO;

@SpringBootTest
class BeneficiaryServiceTest {

    @Autowired
    private IBeneficiaryService beneficiaryService;

    @Test
    void testAddBeneficiary() {

        BeneficiaryDTO beneficiary = new BeneficiaryDTO();

        beneficiary.setBeneficiaryName("Rahul");
        beneficiary.setAccountNumber("123456789012");
        beneficiary.setBankName("Maverick Bank");
        beneficiary.setBranchName("Anna Nagar");
        beneficiary.setIfscCode("MAV0001001");
        beneficiary.setCustomerId(1);

        BeneficiaryDTO savedBeneficiary =
                beneficiaryService.addBeneficiary(beneficiary);

        assertNotNull(savedBeneficiary);
        assertNotNull(savedBeneficiary.getBeneficiaryId());

        assertEquals("Rahul",
                savedBeneficiary.getBeneficiaryName());

        assertEquals("123456789012",
                savedBeneficiary.getAccountNumber());

        assertEquals("Maverick Bank",
                savedBeneficiary.getBankName());

    }

    @Test
    void testGetBeneficiaryById() {

        BeneficiaryDTO beneficiary =
                beneficiaryService.getBeneficiaryById(1);

        assertNotNull(beneficiary);

        assertEquals(1,
                beneficiary.getBeneficiaryId());

    }

    @Test
    void testGetAllBeneficiaries() {

        List<BeneficiaryDTO> beneficiaries =
                beneficiaryService.getAllBeneficiaries();

        assertNotNull(beneficiaries);

    }

    @Test
    void testDeleteBeneficiary() {

        BeneficiaryDTO beneficiary = new BeneficiaryDTO();

        beneficiary.setBeneficiaryName("Delete Beneficiary");
        beneficiary.setAccountNumber("987654321098");
        beneficiary.setBankName("Maverick Bank");
        beneficiary.setBranchName("Tambaram");
        beneficiary.setIfscCode("MAV0002002");
        beneficiary.setCustomerId(1);

        BeneficiaryDTO savedBeneficiary =
                beneficiaryService.addBeneficiary(beneficiary);

        String result =
                beneficiaryService.deleteBeneficiary(
                        savedBeneficiary.getBeneficiaryId());

        assertEquals("Beneficiary Deleted Successfully",
                result);

    }

}