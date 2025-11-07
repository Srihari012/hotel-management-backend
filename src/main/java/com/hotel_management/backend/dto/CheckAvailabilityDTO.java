package com.hotel_management.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckAvailabilityDTO {
    private String roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
}
