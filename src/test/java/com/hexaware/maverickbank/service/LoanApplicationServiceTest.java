package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.LoanApplicationDTO;

@SpringBootTest
class LoanApplicationServiceTest {

    @Autowired
    private ILoanApplicationService loanApplicationService;

    @Test
    void testApplyLoan() {

        LoanApplicationDTO application = new LoanApplicationDTO();

        application.setRequestedAmount(new BigDecimal("500000"));
        application.setPurpose("Home Construction");
        application.setCustomerId(1);
        application.setLoanTypeId(1);

        LoanApplicationDTO savedApplication =
                loanApplicationService.applyLoan(application);

        assertNotNull(savedApplication);
        assertNotNull(savedApplication.getApplicationId());

        assertEquals(new BigDecimal("500000"),
                savedApplication.getRequestedAmount());

        assertEquals("Home Construction",
                savedApplication.getPurpose());

    }

    @Test
    void testGetApplicationById() {

        LoanApplicationDTO application =
                loanApplicationService.getApplicationById(1);

        assertNotNull(application);

        assertEquals(1,
                application.getApplicationId());

    }

    @Test
    void testGetAllApplications() {

        List<LoanApplicationDTO> applications =
                loanApplicationService.getAllApplications();

        assertNotNull(applications);

    }

    @Test
    void testUpdateLoanStatus() {

        LoanApplicationDTO updatedApplication =
                loanApplicationService.updateLoanStatus(1, "APPROVED");

        assertEquals("APPROVED",
                updatedApplication.getStatus());

    }

}