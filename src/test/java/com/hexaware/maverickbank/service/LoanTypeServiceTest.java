package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.LoanTypeDTO;

@SpringBootTest
class LoanTypeServiceTest {

    @Autowired
    private ILoanTypeService loanTypeService;

    @Test
    void testAddLoanType() {

        LoanTypeDTO loanType = new LoanTypeDTO();

        loanType.setLoanName("Car Loan");
        loanType.setInterestRate(new BigDecimal("8.50"));
        loanType.setMaxAmount(new BigDecimal("1000000"));
        loanType.setTenureMonths(60);

        LoanTypeDTO savedLoanType =
                loanTypeService.addLoanType(loanType);

        assertNotNull(savedLoanType);
        assertNotNull(savedLoanType.getLoanTypeId());

        assertEquals("Car Loan",
                savedLoanType.getLoanName());

        assertEquals(new BigDecimal("8.50"),
                savedLoanType.getInterestRate());

        assertEquals(60,
                savedLoanType.getTenureMonths());

    }

    @Test
    void testGetLoanTypeById() {

        LoanTypeDTO loanType =
                loanTypeService.getLoanTypeById(1);

        assertNotNull(loanType);

        assertEquals(1,
                loanType.getLoanTypeId());

    }

    @Test
    void testGetAllLoanTypes() {

        List<LoanTypeDTO> loanTypes =
                loanTypeService.getAllLoanTypes();

        assertNotNull(loanTypes);

    }

    @Test
    void testUpdateLoanType() {

        LoanTypeDTO loanType = new LoanTypeDTO();

        loanType.setLoanName("Updated Home Loan");
        loanType.setInterestRate(new BigDecimal("7.25"));
        loanType.setMaxAmount(new BigDecimal("5000000"));
        loanType.setTenureMonths(240);

        LoanTypeDTO updatedLoanType =
                loanTypeService.updateLoanType(1, loanType);

        assertEquals("Updated Home Loan",
                updatedLoanType.getLoanName());

        assertEquals(new BigDecimal("7.25"),
                updatedLoanType.getInterestRate());

        assertEquals(240,
                updatedLoanType.getTenureMonths());

    }

    @Test
    void testDeleteLoanType() {

        LoanTypeDTO loanType = new LoanTypeDTO();

        loanType.setLoanName("Education Loan");
        loanType.setInterestRate(new BigDecimal("9.00"));
        loanType.setMaxAmount(new BigDecimal("2000000"));
        loanType.setTenureMonths(84);

        LoanTypeDTO savedLoanType =
                loanTypeService.addLoanType(loanType);

        String result =
                loanTypeService.deleteLoanType(savedLoanType.getLoanTypeId());

        assertEquals("Loan Type Deleted Successfully",
                result);

    }

}