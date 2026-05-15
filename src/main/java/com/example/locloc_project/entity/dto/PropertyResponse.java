package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PropertyResponse {
    private Long id;
    private String description;
    private String address;
    private String city;
    private Long ownerId;
}
