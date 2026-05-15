package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PropertyRequest {
    private String description;
    private String address;
    private String city;
//     si l'admin doit choisir le owner
//     private Long ownerId;
}
