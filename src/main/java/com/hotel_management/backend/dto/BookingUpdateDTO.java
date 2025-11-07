package com.hotel_management.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingUpdateDTO {
    private String bookingId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;
}
