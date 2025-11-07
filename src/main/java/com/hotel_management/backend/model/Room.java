package com.hotel_management.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Room {

    @Id
    private String roomId;
    private String roomNo;
    private String branchId;
    private String name;
    private String type;
    private double price;
    private String description;
    private List<String> amenities;
    private String imageUrl;
    private String status;
}
