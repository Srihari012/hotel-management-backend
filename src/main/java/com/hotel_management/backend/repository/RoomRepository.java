package com.hotel_management.backend.repository;

import com.hotel_management.backend.model.Room;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends MongoRepository<Room,String> {

    void deleteAllByBranchId(String branchId);
    List<Room> findByBranchId(String branchId);
}
