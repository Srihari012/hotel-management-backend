package com.hotel_management.backend.service;

import com.hotel_management.backend.model.Room;
import com.hotel_management.backend.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingService bookingService;

    public Room addRoom(Room room){
        return roomRepository.save(room);
    }

    public List<Room> getRoomsByBranch(String branchId){
        return roomRepository.findByBranchId(branchId);
    }

    public Room getRoomById(String roomId){
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room Not Found"));
    }

    public Room updateRoom(Room updatedRoom){
        Room room = roomRepository.findById(updatedRoom.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room Not found"));

        room.setName(updatedRoom.getName());
        room.setType(updatedRoom.getType());
        room.setPrice(updatedRoom.getPrice());
        room.setDescription(updatedRoom.getDescription());
        room.setAmenities(updatedRoom.getAmenities());
        room.setStatus(updatedRoom.getStatus());

        return roomRepository.save(room);
    }

    public void deleteRoom(String roomId){
        roomRepository.deleteById(roomId);
    }

    public void deleteByBranch(String branchId){
        roomRepository.deleteAllByBranchId(branchId);
    }

    public List<Room> availableRooms(String branchId, LocalDate checkIn, LocalDate checkOut) {
        List<Room> rooms = roomRepository.findByBranchId(branchId);

        List<Room> updatedRooms = rooms.stream()
                .peek(room -> {
                    boolean isAvailable = bookingService.isRoomAvailable(room.getRoomId(), checkIn, checkOut);
                    room.setStatus(isAvailable ? "Vacant" : "Occupied");
                })
                .collect(Collectors.toList());

        return updatedRooms;
    }


}
