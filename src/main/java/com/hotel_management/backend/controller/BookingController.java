package com.hotel_management.backend.controller;

import com.hotel_management.backend.dto.BookingUpdateDTO;
import com.hotel_management.backend.dto.CheckAvailabilityDTO;
import com.hotel_management.backend.model.Booking;
import com.hotel_management.backend.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hotel/booking")
@CrossOrigin("*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/bookroom")
    public ResponseEntity<Booking> bookRoom(@RequestBody Booking booking) {
        return new ResponseEntity<>(bookingService.bookRoom(booking), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return new ResponseEntity<>(bookingService.getAllBookings(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookingById(@PathVariable String id) {
        try {
            return new ResponseEntity<>(bookingService.getBookingById(id), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateBooking(@RequestBody BookingUpdateDTO dto) {
        try {
            return new ResponseEntity<>(bookingService.updateBooking(dto), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<String> cancelBooking(@PathVariable String id) {
        bookingService.cancelBooking(id);
        return new ResponseEntity<>("Booking Cancelled Successfully", HttpStatus.OK);
    }

    @PostMapping("/checkAvailability")
    public ResponseEntity<Boolean> checkAvailability(@RequestBody CheckAvailabilityDTO dto) {
        return new ResponseEntity<>(
                bookingService.isRoomAvailable(dto.getRoomId(), dto.getCheckInDate(), dto.getCheckOutDate()),
                HttpStatus.OK
        );
    }

    @GetMapping("/myreservations/{userId}")
    public ResponseEntity<List<Booking>> MyReservations(@PathVariable String userId){
        return new ResponseEntity<>(bookingService.MyReservations(userId),HttpStatus.OK);
    }

}
