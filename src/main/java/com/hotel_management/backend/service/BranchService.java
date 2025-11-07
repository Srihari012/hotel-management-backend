package com.hotel_management.backend.service;

import com.hotel_management.backend.model.Branch;
import com.hotel_management.backend.repository.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BranchService {

    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private RoomService roomService;

    public Branch addBranch(Branch branch){
        return branchRepository.save(branch);
    }

    public List<Branch> getAllBranch(){
        return branchRepository.findAll();
    }

    public Branch updateBranch(Branch updatedbranch){
        Branch branch = branchRepository.findById(updatedbranch.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch Not Found"));

        branch.setAddress(updatedbranch.getAddress());
        branch.setName(updatedbranch.getName());
        branch.setLocation(updatedbranch.getLocation());
        branch.setContactNumber(updatedbranch.getContactNumber());

        return branchRepository.save(branch);
    }

    @Transactional
    public void deleteBranch(String branchId) {
        roomService.deleteByBranch(branchId);
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found"));
        branchRepository.delete(branch);
    }
}
