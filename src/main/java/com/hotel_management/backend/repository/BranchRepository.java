package com.hotel_management.backend.repository;

import com.hotel_management.backend.model.Branch;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepository extends MongoRepository<Branch,String> {
}
