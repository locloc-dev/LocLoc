package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class PropertyRequest {
    private String description;
    private String address;
    private String city;
    private List<String> images;
}
