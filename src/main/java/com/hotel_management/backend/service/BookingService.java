package com.hotel_management.backend.service;

import com.hotel_management.backend.dto.BookingUpdateDTO;
import com.hotel_management.backend.model.Booking;
import com.hotel_management.backend.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking bookRoom(Booking booking) {

        if (booking.getCheckInDate().isAfter(booking.getCheckOutDate())) {
            throw new RuntimeException("Check-in date must be before check-out date");
        }

        // Check if room is available
        if (!isRoomAvailable(booking.getRoomId(), booking.getCheckInDate(), booking.getCheckOutDate())) {
            throw new RuntimeException("Room is not available for the selected dates");
        }
        booking.setStatus("confirmed");
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(String bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public List<Booking> getBookingsByUser(String userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getBookingsByBranch(String branchId) {
        return bookingRepository.findByBranchId(branchId);
    }

    public Booking updateBooking(BookingUpdateDTO dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!isRoomAvailable(booking.getRoomId(), dto.getCheckInDate(), dto.getCheckOutDate())) {
            throw new RuntimeException("Updated dates conflict with an existing booking");
        }

        if (dto.getCheckInDate() != null) booking.setCheckInDate(dto.getCheckInDate());
        if (dto.getCheckOutDate() != null) booking.setCheckOutDate(dto.getCheckOutDate());
        if (dto.getStatus() != null) booking.setStatus(dto.getStatus());

        return bookingRepository.save(booking);
    }

    public void cancelBooking(String bookingId) {
        Booking booking = getBookingById(bookingId);
        booking.setStatus("cancelled");
        bookingRepository.save(booking);
    }

    public boolean isRoomAvailable(String roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        List<Booking> bookings = bookingRepository.findByRoomId(roomId);

        for (Booking booking : bookings) {
            if (booking.getStatus().equalsIgnoreCase("confirmed")) {
                boolean isOverlapping = !(checkOutDate.isBefore(booking.getCheckInDate()) ||
                        checkInDate.isAfter(booking.getCheckOutDate()));

                if (isOverlapping) {
                    return false;
                }
            }
        }

        return true;
    }


    public List<Booking> MyReservations(String userId) {
        List<Booking> allReservations = getAllBookings();

        return allReservations.stream()
                .filter(booking -> booking.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
}


