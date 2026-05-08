package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ListingResponse {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String type;
    private String status;
}