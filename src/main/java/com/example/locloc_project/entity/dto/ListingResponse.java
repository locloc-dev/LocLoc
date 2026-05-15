package com.example.locloc_project.entity.dto;

import com.example.locloc_project.enums.ListingStatus;
import com.example.locloc_project.enums.ListingType;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class ListingResponse {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private ListingType type;
    private ListingStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;

    private Long propertyId;
}