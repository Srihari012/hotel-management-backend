package com.hotel_management.backend.controller;

import com.hotel_management.backend.model.Branch;
import com.hotel_management.backend.service.BranchService;
import com.hotel_management.backend.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel/branch")
@CrossOrigin("*")
public class BranchController {

    @Autowired
    private BranchService branchService;

    @PostMapping()
    public ResponseEntity<Branch> addBranch(@RequestBody Branch branch){
        return new ResponseEntity<>(branchService.addBranch(branch), HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<Branch>> getAllBranches(){
        return new ResponseEntity<>(branchService.getAllBranch(),HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<Branch> updateBranch(@RequestBody Branch branch){
        return new ResponseEntity<>(branchService.updateBranch(branch),HttpStatus.OK);
    }

    @DeleteMapping()
    public ResponseEntity<String> deleteBranch(@RequestParam("branchId") String branchId) {
        branchService.deleteBranch(branchId);
        return new ResponseEntity<>("Branch deleted successfully", HttpStatus.OK);
    }

}
