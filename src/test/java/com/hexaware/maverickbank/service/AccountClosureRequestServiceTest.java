package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.AccountClosureRequestDTO;

@SpringBootTest
class AccountClosureRequestServiceTest {

    @Autowired
    private IAccountClosureRequestService accountClosureRequestService;

    @Test
    void testCreateRequest() {

        AccountClosureRequestDTO request = new AccountClosureRequestDTO();

        request.setReason("Account no longer required");
        request.setStatus("PENDING");
        request.setAccountId(1);
        request.setCustomerId(1);
        request.setReviewedBy(1);

        AccountClosureRequestDTO savedRequest =
                accountClosureRequestService.createRequest(request);

        assertNotNull(savedRequest);
        assertNotNull(savedRequest.getRequestId());

        assertEquals("Account no longer required",
                savedRequest.getReason());

        assertEquals("PENDING",
                savedRequest.getStatus());

    }

    @Test
    void testGetRequestById() {

        AccountClosureRequestDTO request =
                accountClosureRequestService.getRequestById(1);

        assertNotNull(request);

        assertEquals(1,
                request.getRequestId());

    }

    @Test
    void testGetAllRequests() {

        List<AccountClosureRequestDTO> requests =
                accountClosureRequestService.getAllRequests();

        assertNotNull(requests);

    }

    @Test
    void testUpdateRequestStatus() {

        AccountClosureRequestDTO updatedRequest =
                accountClosureRequestService.updateRequestStatus(1, "APPROVED");

        assertEquals("APPROVED",
                updatedRequest.getStatus());

    }

}