package com.hotel_management.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Branch {

    @Id
    private String branchId;
    private String name;
    private String location;
    private String address;
    private String contactNumber;
    private String imageUrl;
}
