package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.BranchDTO;

@SpringBootTest
class BranchServiceTest {

    @Autowired
    private IBranchService branchService;

    @Test
    void testAddBranch() {

        BranchDTO branch = new BranchDTO();

        branch.setBranchName("Anna Nagar Branch");
        branch.setIfscCode("MAV0001001");
        branch.setAddress("Anna Nagar");
        branch.setCity("Chennai");
        branch.setState("Tamil Nadu");

        BranchDTO savedBranch = branchService.addBranch(branch);

        assertNotNull(savedBranch);
        assertNotNull(savedBranch.getBranchId());

        assertEquals("Anna Nagar Branch", savedBranch.getBranchName());
        assertEquals("MAV0001001", savedBranch.getIfscCode());
        assertEquals("Chennai", savedBranch.getCity());

    }

    @Test
    void testGetBranchById() {

        BranchDTO branch = branchService.getBranchById(2);

        assertNotNull(branch);
        assertEquals(2, branch.getBranchId());

    }

    @Test
    void testGetAllBranches() {

        List<BranchDTO> branches = branchService.getAllBranches();

        assertNotNull(branches);

    }

    @Test
    void testUpdateBranch() {

        BranchDTO branch = new BranchDTO();

        branch.setBranchName("Updated Branch");
        branch.setIfscCode("MAV999999");
        branch.setAddress("Updated Address");
        branch.setCity("Coimbatore");
        branch.setState("Tamil Nadu");

        BranchDTO updatedBranch = branchService.updateBranch(2, branch);

        assertEquals("Updated Branch", updatedBranch.getBranchName());
        assertEquals("MAV999999", updatedBranch.getIfscCode());
        assertEquals("Coimbatore", updatedBranch.getCity());

    }

    @Test
    void testDeleteBranch() {

        BranchDTO branch = new BranchDTO();

        branch.setBranchName("Delete Branch");
        branch.setIfscCode("MAVDELETE01");
        branch.setAddress("Delete Address");
        branch.setCity("Madurai");
        branch.setState("Tamil Nadu");

        BranchDTO savedBranch = branchService.addBranch(branch);

        String result = branchService.deleteBranch(savedBranch.getBranchId());

        assertEquals("Branch Deleted Successfully", result);

    }

}