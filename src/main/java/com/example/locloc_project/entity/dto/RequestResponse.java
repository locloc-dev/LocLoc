package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RequestResponse {

    private Long id;
    private String status;
    private String type;
}