package com.example.locloc_project.dto;

import com.example.locloc_project.enums.PropertyStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class PropertyResponse {
    private Long id;
    private String description;
    private String address;
    private String city;
    private Long ownerId;
    private PropertyStatus status;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double surface;
    private List<String> images;
}