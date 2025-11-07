package com.hotel_management.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {

    @Id
    private String bookingId;
    private String userId;
    private String roomId;
    private String branchName;
    private String roomNo;
    private String branchId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status; //confirmed/cancelled
}
