package com.hotel_management.backend.controller;

import com.hotel_management.backend.model.Room;
import com.hotel_management.backend.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hotel/room")
@CrossOrigin("*")
public class Roomcontroller {

    @Autowired
    private RoomService roomService;

    @PostMapping()
    public ResponseEntity<?> addRoom(@RequestBody Room room){
        try{
            return new ResponseEntity<>(roomService.addRoom(room), HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>("Room already exists",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping()
    public ResponseEntity<List<Room>> getRoomsByBranch(@RequestParam String branchId){
        return new ResponseEntity<>(roomService.getRoomsByBranch(branchId),HttpStatus.OK);
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<?> getRoomById(@PathVariable String roomId){
        try{
            return new ResponseEntity<>(roomService.getRoomById(roomId),HttpStatus.OK);
        }
        catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping()
    public ResponseEntity<?> updateRoom(@RequestBody Room room){
        try{
            return new ResponseEntity<>(roomService.updateRoom(room),HttpStatus.OK);
        }
        catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable String roomId) {
        roomService.deleteRoom(roomId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
    }

    @GetMapping("/availablerooms")
    public ResponseEntity<List<Room>> availableRooms(
            @RequestParam String branchId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut
    ) {
        return new ResponseEntity<>(
                roomService.availableRooms(branchId, checkIn, checkOut),
                HttpStatus.OK
        );
    }


}
